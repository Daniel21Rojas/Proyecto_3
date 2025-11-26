package com.gestionraciones.controlador;

import com.gestionraciones.modelo.Racion;
import java.util.ArrayList;

public class GestorRaciones {
    private ArrayList<Racion> raciones;
    
    public GestorRaciones() {
        this.raciones = new ArrayList<>();
    }
    
    // CREATE
    public boolean agregar(Racion racion) {
        if (buscar(racion.getId()) != null) {
            return false;
        }
        return raciones.add(racion);
    }
    
    // READ
    public Racion buscar(String id) {
        for (Racion racion : raciones) {
            if (racion.getId().equals(id)) {
                return racion;
            }
        }
        return null;
    }
    
    // UPDATE
    public boolean actualizar(Racion racionActualizada) {
        for (int i = 0; i < raciones.size(); i++) {
            if (raciones.get(i).getId().equals(racionActualizada.getId())) {
                raciones.set(i, racionActualizada);
                return true;
            }
        }
        return false;
    }
    
    // DELETE
    public boolean eliminar(String id) {
        Racion racion = buscar(id);
        if (racion != null) {
            return raciones.remove(racion);
        }
        return false;
    }
    
    // LIST
    public ArrayList<Racion> listar() {
        return raciones;
    }
    
    public int obtenerTamaño() {
        return raciones.size();
    }
    
    public boolean estaVacio() {
        return raciones.isEmpty();
    }
}