module com.gestionraciones.sistema_raciones {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;

    opens com.gestionraciones.sistema_raciones to javafx.fxml;
    opens com.gestionraciones.controlador to javafx.fxml;
    opens com.gestionraciones.modelo to javafx.base;
    
    exports com.gestionraciones.sistema_raciones;
    exports com.gestionraciones.controlador;
    exports com.gestionraciones.modelo;
}