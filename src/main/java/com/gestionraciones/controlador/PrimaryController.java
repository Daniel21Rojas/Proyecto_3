package com.gestionraciones.controlador;

import com.gestionraciones.modelo.Racion;
import com.gestionraciones.sistema_raciones.App;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;

public class PrimaryController {
    
    @FXML private TextField txtId;
    @FXML private TextField txtNombre;
    @FXML private TextField txtCalorias;
    @FXML private TextField txtCategoria;
    @FXML private TextArea txtDescripcion;
    @FXML private TableView<Racion> tableRaciones;
    @FXML private TableColumn<Racion, String> colId;
    @FXML private TableColumn<Racion, String> colNombre;
    @FXML private TableColumn<Racion, Double> colCalorias;
    @FXML private TableColumn<Racion, String> colCategoria;
    
    private GestorRaciones gestor;
    private ObservableList<Racion> listaObservable;
    
    @FXML
    public void initialize() {
        gestor = new GestorRaciones();
        listaObservable = FXCollections.observableArrayList();
        
        // Configurar columnas de la tabla
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCalorias.setCellValueFactory(new PropertyValueFactory<>("calorias"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        
        tableRaciones.setItems(listaObservable);
        
        // Listener para cargar datos al seleccionar una fila
        tableRaciones.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldSelection, newSelection) -> {
                if (newSelection != null) {
                    cargarDatosEnFormulario(newSelection);
                }
            }
        );
        
        cargarDatosIniciales();
    }
    
    private void cargarDatosIniciales() {
        gestor.agregar(new Racion("0.1", "Desayuno Completo", 500, "Desayuno", "Incluye frutas y cereales"));
        gestor.agregar(new Racion("0.2", "Almuerzo Ejecutivo", 650, "Almuerzo", "Menú balanceado"));
        gestor.agregar(new Racion("0.3", "Cena Ligera", 350, "Cena", "Opción saludable"));
        actualizarTabla();
    }
    
    @FXML
    private void agregar() {
        if (validarCampos()) {
            Racion nuevaRacion = crearRacionDesdeFormulario();
            if (gestor.agregar(nuevaRacion)) {
                mostrarAlerta("Éxito", "Ración agregada correctamente", Alert.AlertType.INFORMATION);
                actualizarTabla();
                limpiarFormulario();
            } else {
                mostrarAlerta("Error", "El ID ya existe", Alert.AlertType.ERROR);
            }
        }
    }
    
    @FXML
    private void buscar() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            mostrarAlerta("Error", "Ingrese un ID para buscar", Alert.AlertType.WARNING);
            return;
        }
        
        Racion racion = gestor.buscar(id);
        if (racion != null) {
            cargarDatosEnFormulario(racion);
            mostrarAlerta("Encontrado", "Ración encontrada", Alert.AlertType.INFORMATION);
        } else {
            mostrarAlerta("No encontrado", "No existe una ración con ese ID", Alert.AlertType.WARNING);
        }
    }
    
    @FXML
    private void actualizar() {
        if (validarCampos()) {
            Racion racionActualizada = crearRacionDesdeFormulario();
            if (gestor.actualizar(racionActualizada)) {
                mostrarAlerta("Éxito", "Ración actualizada correctamente", Alert.AlertType.INFORMATION);
                actualizarTabla();
                limpiarFormulario();
            } else {
                mostrarAlerta("Error", "No se encontró la ración a actualizar", Alert.AlertType.ERROR);
            }
        }
    }
    
    @FXML
    private void eliminar() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            mostrarAlerta("Error", "Ingrese un ID para eliminar", Alert.AlertType.WARNING);
            return;
        }
        
        if (gestor.eliminar(id)) {
            mostrarAlerta("Éxito", "Ración eliminada correctamente", Alert.AlertType.INFORMATION);
            actualizarTabla();
            limpiarFormulario();
        } else {
            mostrarAlerta("Error", "No se encontró la ración a eliminar", Alert.AlertType.ERROR);
        }
    }
    
    @FXML
    private void listar() {
        actualizarTabla();
        mostrarAlerta("Lista", "Total de raciones: " + gestor.obtenerTamaño(), Alert.AlertType.INFORMATION);
    }
    
    @FXML
    private void limpiar() {
        limpiarFormulario();
    }
    
    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
    
    private void actualizarTabla() {
        listaObservable.clear();
        listaObservable.addAll(gestor.listar());
    }
    
    private void cargarDatosEnFormulario(Racion racion) {
        txtId.setText(racion.getId());
        txtNombre.setText(racion.getNombre());
        txtCalorias.setText(String.valueOf(racion.getCalorias()));
        txtCategoria.setText(racion.getCategoria());
        txtDescripcion.setText(racion.getDescripcion());
    }
    
    private Racion crearRacionDesdeFormulario() {
        return new Racion(
            txtId.getText().trim(),
            txtNombre.getText().trim(),
            Double.parseDouble(txtCalorias.getText().trim()),
            txtCategoria.getText().trim(),
            txtDescripcion.getText().trim()
        );
    }
    
    private boolean validarCampos() {
        if (txtId.getText().trim().isEmpty() || 
            txtNombre.getText().trim().isEmpty() ||
            txtCalorias.getText().trim().isEmpty() ||
            txtCategoria.getText().trim().isEmpty()) {
            mostrarAlerta("Error", "Todos los campos son obligatorios", Alert.AlertType.ERROR);
            return false;
        }
        
        try {
            Double.parseDouble(txtCalorias.getText().trim());
        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "Las calorías deben ser un número válido", Alert.AlertType.ERROR);
            return false;
        }
        
        return true;
    }
    
    private void limpiarFormulario() {
        txtId.clear();
        txtNombre.clear();
        txtCalorias.clear();
        txtCategoria.clear();
        txtDescripcion.clear();
        tableRaciones.getSelectionModel().clearSelection();
    }
    
    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}