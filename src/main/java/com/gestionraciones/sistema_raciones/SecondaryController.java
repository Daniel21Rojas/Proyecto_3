package com.gestionraciones.sistema_raciones;

import com.gestionraciones.sistema_raciones.App;
import javafx.fxml.FXML;
import java.io.IOException;

public class SecondaryController {

    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
}