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
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonBar.ButtonData;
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
        stage.setOnCloseRequest(e ->{
            Alert confirmacion = new Alert(AlertType.CONFIRMATION, "Quieres salir de la aplicación");
            confirmacion.initOwner(ventana);
            confirmacion.setTitle("Salir");
            confirmacion.setHeaderText("¿Salir?");
            aplicarEstilos(confirmacion);
            Optional<ButtonType> respuesta = confirmacion.showAndWait();
            if (respuesta.isEmpty() || respuesta.get().getButtonData() != ButtonData.OK_DONE) {
                e.consume();
            }
        });

        Scene scene = new Scene(raiz, 620, 380);
        scene.getStylesheets().add(getClass().getResource("libros.css").toExternalForm());
        stage.setTitle("B2.6 — Mi colección de libros");
        stage.setScene(scene);
        stage.show();
    }

    /** T1: ventana de información con la ayuda. */
    private void mostrarAyuda() {
        // TODO T1: diálogo de ayuda
        Alert ayuda = new Alert(Alert.AlertType.INFORMATION); // Crea un diálogo informativo.
        ayuda.initOwner(ventana); // Asocia el diálogo a la ventana principal.
        ayuda.setTitle("Ayuda"); // Establece el título de la ventana.
        ayuda.setHeaderText("Mi colección de libros"); // Muestra un encabezado.
        ayuda.setContentText("Usa «Añadir…» para incorporar un libro. Selecciona un libro y pulsa «Eliminar» para quitarlo. «Estadísticas» muestra cuántos libros tienes."); // Explica cómo utilizar la aplicación.
        aplicarEstilos(ayuda); // Aplica al diálogo los estilos de la ventana principal.
        ayuda.showAndWait(); // Muestra el diálogo y espera a que se cierre.

    }

    /** T2: elimina el libro seleccionado, previa confirmación. */
    private void eliminar() {
        String libro = lista.getSelectionModel().getSelectedItem();

        // TODO T2: aviso si no hay selección y confirmación con botones propios
        if (libro == null){
            Alert aviso = new Alert(AlertType.WARNING, "Seleciona un libro");
            aviso.initOwner(ventana);
            aviso.setTitle("ningun libro selecionado");
            aviso.setHeaderText(null);
            aplicarEstilos(aviso);
            aviso.showAndWait();
            return;
        } 

        ButtonType botonEliminar = new ButtonType("", ButtonData.OK_DONE);
        ButtonType botonCancelar = new ButtonType("", ButtonData.CANCEL_CLOSE);
        Alert confirmacion = new Alert(AlertType.CONFIRMATION);                    
            confirmacion.initOwner(ventana);
            confirmacion.setTitle("Confirmar eliminacion");
            confirmacion.setHeaderText("¿Eliminar este libro?");
            confirmacion.setContentText(libro);
            aplicarEstilos(confirmacion);
            Optional<ButtonType> respuesta = confirmacion.showAndWait();
            if (respuesta.isPresent() && respuesta.get().getButtonData() == ButtonData.OK_DONE) {
                libros.remove(libro);
                actualizarEstadisticas();
            }
            return;
    }

    /** T3: pide un libro nuevo con un diálogo de texto. */
    private void anadir() {
        // TODO T3: TextInputDialog
        TextInputDialog nuevoLibro = new TextInputDialog();
        nuevoLibro.initOwner(ventana);
        nuevoLibro.setTitle("Añadir Libro");
        nuevoLibro.setHeaderText("Añadir un nuevo libro");
        nuevoLibro.setContentText("Titulo y Autor:");
        aplicarEstilos(nuevoLibro);
        Optional<String> respuesta = nuevoLibro.showAndWait();
        respuesta.map(texto -> texto.trim())
                .filter(texto -> !texto.isEmpty())
                .ifPresent(texto -> {
                    libros.add(texto);
                    actualizarEstadisticas();
                });
    }

    /** T4: ventana no modal de estadísticas. Solo puede haber una abierta. */
    private void mostrarEstadisticas() {
        // TODO T4: Stage no modal de una sola instancia
    
    if (ventanaEstadisticas != null && ventanaEstadisticas.isShowing()) {
        ventanaEstadisticas.toFront();
        ventanaEstadisticas.requestFocus();
        return;
    }
    
    ventanaEstadisticas = new Stage();
    ventanaEstadisticas.initOwner(ventana);
    ventanaEstadisticas.setTitle("Estadisticas");

    Label titulo = new Label("Cantidad de libros en la colección");
    lblNumLibros = new Label();
    actualizarEstadisticas();

    VBox contenido = new VBox(20, titulo, lblNumLibros);
    contenido.setAlignment(Pos.CENTER);
    BorderPane borderPaneEstadisticas = new BorderPane(contenido);
    Scene escenaEstadisticas = new Scene(borderPaneEstadisticas,300,150);
    escenaEstadisticas.getStylesheets().addAll(ventana.getScene().getStylesheets());
    ventanaEstadisticas.setScene(escenaEstadisticas);

    ventanaEstadisticas.setOnHidden(e-> {
        ventanaEstadisticas = null;
        lblNumLibros = null;
    });

    ventanaEstadisticas.show();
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
