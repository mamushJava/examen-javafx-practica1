package edu.rico.tutorial.tutorialclase.controllers;

import edu.rico.tutorial.tutorialclase.navigation.NavigationAware;
import edu.rico.tutorial.tutorialclase.navigation.NavigationManager;
import edu.rico.tutorial.tutorialclase.navigation.ViewType;
import javafx.fxml.FXML;

public class AyudaController implements NavigationAware {
    private NavigationManager manager;

    @Override
    public void setNavigationManager(NavigationManager manager) {
        this.manager = manager;
    }

    @FXML private void volverInicio() { manager.navegarA(ViewType.INICIO); }
}