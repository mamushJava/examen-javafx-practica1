package edu.rico.tutorial.tutorialclase.navigation;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URL;

public class NavigationManager {
    private final BorderPane layoutPrincipal;

    public NavigationManager(BorderPane layoutPrincipal) {
        this.layoutPrincipal = layoutPrincipal;
    }

    public void navegarA(ViewType destino) {
        URL ubicacion = getClass().getResource(destino.getRutaFXML());
        if (ubicacion == null) {
            throw new IllegalArgumentException("No existe el FXML: " + destino.getRutaFXML());
        }

        FXMLLoader loader = new FXMLLoader(ubicacion);
        Parent nuevaVista;
        try {
            nuevaVista = loader.load();
        } catch (IOException e) {
            throw new UncheckedIOException("Error al cargar " + destino, e);
        }

        Object controlador = loader.getController();
        if (controlador instanceof NavigationAware navegable) {
            navegable.setNavigationManager(this);
        }

        layoutPrincipal.setCenter(nuevaVista);
    }
}