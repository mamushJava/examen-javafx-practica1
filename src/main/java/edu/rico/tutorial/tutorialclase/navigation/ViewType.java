package edu.rico.tutorial.tutorialclase.navigation;

public enum ViewType {
    INICIO("inicio-view.fxml", "Inicio"),
    CATALOGO("catalogo-view.fxml", "Catálogo"),
    AYUDA("ayuda-view.fxml", "Ayuda");

    private final String nombreFXML;
    private final String titulo;

    ViewType(String nombreFXML, String titulo) {
        this.nombreFXML = nombreFXML;
        this.titulo = titulo;
    }

    public String getRutaFXML() {
        return "/edu/rico/tutorial/tutorialclase/views/" + nombreFXML;
    }

    public String getTitulo() {
        return titulo;
    }
}