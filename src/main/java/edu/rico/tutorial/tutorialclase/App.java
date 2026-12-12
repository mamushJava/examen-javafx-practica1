package edu.rico.tutorial.tutorialclase;

import edu.rico.tutorial.tutorialclase.controllers.MainLayoutController;
import edu.rico.tutorial.tutorialclase.navigation.NavigationManager;
import edu.rico.tutorial.tutorialclase.navigation.ViewType;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage ventana) throws IOException {
        // 1. Cargar el marco principal
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/edu/rico/tutorial/tutorialclase/views/main-layout.fxml"));
        BorderPane layoutPrincipal = loader.load();

        // 2. Recuperar su controlador y crear el gestor
        MainLayoutController mainController = loader.getController();
        NavigationManager manager = new NavigationManager(layoutPrincipal);

        // 3. Darle el gestor al controlador del menú
        mainController.setNavigationManager(manager);

        // 4. Navegar a la primera vista
        manager.navegarA(ViewType.INICIO);

        // 5. Mostrar ventana
        Scene escena = new Scene(layoutPrincipal, 760, 460);
        ventana.setTitle("Biblioteca de recursos");
        ventana.setScene(escena);
        ventana.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}