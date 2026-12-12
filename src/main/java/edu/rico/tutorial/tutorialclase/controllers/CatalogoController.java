package edu.rico.tutorial.tutorialclase.controllers;

import edu.rico.tutorial.tutorialclase.navigation.NavigationAware;
import edu.rico.tutorial.tutorialclase.navigation.NavigationManager;
import edu.rico.tutorial.tutorialclase.navigation.ViewType;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class CatalogoController implements NavigationAware {
    @FXML private TextField txtBusqueda;
    @FXML private Label lblTexto;

    private NavigationManager manager;

    @Override
    public void setNavigationManager(NavigationManager manager) {
        this.manager = manager;
    }

    @FXML
    private void initialize() {
        txtBusqueda.textProperty().addListener((obs, anterior, nuevo) -> {
            lblTexto.setText("Texto escrito: " + nuevo);
        });
    }

    @FXML private void irAAyuda() { manager.navegarA(ViewType.AYUDA); }
}