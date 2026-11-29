package ejer_2_6;

import java.util.Optional;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/** B2.6 — Mi colección de libros: ventanas modales y no modales. */
public class Main extends Application {

    private final ObservableList<String> libros = FXCollections.observableArrayList(
            "Cien años de soledad — Gabriel García Márquez",
            "Os Eoas — Eduardo Pondal",
            "Frankenstein — Mary Shelley",
            "La sombra del viento — Carlos Ruiz Zafón");
    private final ListView<String> lista = new ListView<>(libros);
    private Stage ventana;                 // ventana principal
    private Stage ventanaEstadisticas;     // ventana no modal (T4)
    private Label lblNumLibros;            // dato que muestra la ventana de estadísticas

    @Override
    public void start(Stage stage) {
        ventana = stage;

        // ---------- Barra superior ----------
        Label titulo = new Label("Mi colección de libros");
        titulo.getStyleClass().add("titulo");
        Button btnAyuda = new Button("?");
        btnAyuda.setId("btnAyuda");
        Region espacio = new Region();
        HBox.setHgrow(espacio, Priority.ALWAYS);
        HBox barraSuperior = new HBox(titulo, espacio, btnAyuda);
        barraSuperior.getStyleClass().add("barra-superior");
        barraSuperior.setAlignment(Pos.CENTER_LEFT);

        // ---------- Lista y botones ----------
        lista.setId("lista");
        Button btnAnadir = new Button("Añadir…");
        btnAnadir.setId("btnAnadir");
        Button btnEliminar = new Button("Eliminar");
        btnEliminar.setId("btnEliminar");
        Button btnEstadisticas = new Button("Estadísticas");
        btnEstadisticas.setId("btnEstadisticas");
        VBox panelBotones = new VBox(8, btnAnadir, btnEliminar, btnEstadisticas);
        panelBotones.getStyleClass().add("panel-botones");
        panelBotones.setPrefWidth(150);

        HBox contenido = new HBox(14, lista, panelBotones);
        contenido.getStyleClass().add("contenido");
        HBox.setHgrow(lista, Priority.ALWAYS);

        BorderPane raiz = new BorderPane(contenido);
        raiz.setTop(barraSuperior);

        // ---------- Acciones ----------
        btnAyuda.setOnAction(e -> mostrarAyuda());
        btnEliminar.setOnAction(e -> eliminar());
        btnAnadir.setOnAction(e -> anadir());
        btnEstadisticas.setOnAction(e -> mostrarEstadisticas());

        // TODO T5: pedir confirmación al cerrar (ampliación)

        Scene scene = new Scene(raiz, 620, 380);
        scene.getStylesheets().add(getClass().getResource("libros.css").toExternalForm());
        stage.setTitle("B2.6 — Mi colección de libros");
        stage.setScene(scene);
        stage.show();
    }

    /** T1: ventana de información con la ayuda. */
    private void mostrarAyuda() {
        // TODO T1: diálogo de ayuda
        
    }

    /** T2: elimina el libro seleccionado, previa confirmación. */
    private void eliminar() {
        String libro = lista.getSelectionModel().getSelectedItem();
        // TODO T2: aviso si no hay selección y confirmación con botones propios
    }

    /** T3: pide un libro nuevo con un diálogo de texto. */
    private void anadir() {
        // TODO T3: TextInputDialog
    }

    /** T4: ventana no modal de estadísticas. Solo puede haber una abierta. */
    private void mostrarEstadisticas() {
        // TODO T4: Stage no modal de una sola instancia
    }

    // =========================================================
    // Métodos terminados: úsalos, no hace falta modificarlos
    // =========================================================

    /** Aplica a un diálogo la misma hoja de estilos que la ventana principal. */
    private void aplicarEstilos(Dialog<?> dialogo) {
        dialogo.getDialogPane().getStylesheets().addAll(ventana.getScene().getStylesheets());
    }

    /** Si la ventana de estadísticas está creada, actualiza su dato. */
    private void actualizarEstadisticas() {
        if (lblNumLibros != null) {
            lblNumLibros.setText(String.valueOf(libros.size()));
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
