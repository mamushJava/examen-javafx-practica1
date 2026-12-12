module edu.rico.tutorial.tutorialclase {
    requires javafx.controls;
    requires javafx.fxml;

    exports edu.rico.tutorial.tutorialclase;
    opens edu.rico.tutorial.tutorialclase.controllers to javafx.fxml;
}