package ejer_2_7;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/** B2.7 — Billete del Transiberiano: gestión del foco. */
public class Main extends Application {

    private static final String TITULO = "B2.7 — Transiberiano";

    private Stage ventana;
    private final Label lblFoco = new Label("Foco: —");
    private final Button btnAyuda = new Button("?");
    private final Label lblNombre = new Label("_Nombre");
    private final TextField txtNombre = new TextField();
    private final Label lblDocumento = new Label("_Documento");
    private final TextField txtDocumento = new TextField();
    private final Label lblDestino = new Label("D_estino");
    private final ComboBox<String> cmbDestino = new ComboBox<>();
    private final Label lblViajeros = new Label("_Viajeros");
    private final TextField txtViajeros = new TextField();
    private final Button btnLimpiar = new Button("Limpiar");
    private final Button btnComprar = new Button("Comprar billete");

    @Override
    public void start(Stage stage) {
        ventana = stage;

        // ---------- Cabecera ----------
        Label titulo = new Label("TRANSIBERIANO · MOSCÚ – VLADIVOSTOK");
        titulo.getStyleClass().add("titulo");
        btnAyuda.setId("btnAyuda");
        Region espacio = new Region();
        HBox.setHgrow(espacio, Priority.ALWAYS);
        HBox cabecera = new HBox(titulo, espacio, btnAyuda);
        cabecera.getStyleClass().add("cabecera");
        cabecera.setAlignment(Pos.CENTER_LEFT);

        // ---------- Formulario ----------
        txtNombre.setId("txtNombre");
        txtNombre.setPromptText("Nombre y apellidos");
        txtDocumento.setId("txtDocumento");
        txtDocumento.setPromptText("8 cifras y una letra");
        cmbDestino.setId("cmbDestino");
        cmbDestino.getItems().addAll("Moscú", "Ekaterimburgo", "Novosibirsk", "Irkutsk", "Vladivostok");
        cmbDestino.setPromptText("Elige destino");
        cmbDestino.setMaxWidth(Double.MAX_VALUE);
        txtViajeros.setId("txtViajeros");
        txtViajeros.setPromptText("De 1 a 6");

        GridPane formulario = new GridPane();
        formulario.getStyleClass().add("formulario");
        formulario.addRow(0, lblNombre, txtNombre);
        formulario.addRow(1, lblDocumento, txtDocumento);
        formulario.addRow(2, lblDestino, cmbDestino);
        formulario.addRow(3, lblViajeros, txtViajeros);
        GridPane.setHgrow(txtNombre, Priority.ALWAYS);

        // ---------- Botones y barra de estado ----------
        btnLimpiar.setId("btnLimpiar");
        btnComprar.setId("btnComprar");
        HBox botones = new HBox(10, btnLimpiar, btnComprar);
        botones.getStyleClass().add("botones");
        botones.setAlignment(Pos.CENTER_RIGHT);
        lblFoco.setId("lblFoco");
        HBox barraEstado = new HBox(lblFoco);
        barraEstado.getStyleClass().add("barra-estado");

        BorderPane raiz = new BorderPane();
        raiz.setTop(cabecera);
        raiz.setCenter(new VBox(formulario, botones));
        raiz.setBottom(barraEstado);

        btnAyuda.setOnAction(e -> mostrarAyuda());
        btnLimpiar.setOnAction(e -> limpiar());
        btnComprar.setOnAction(e -> comprar());

        Scene scene = new Scene(raiz, 560, 400);
        scene.getStylesheets().add(getClass().getResource("billete.css").toExternalForm());

        // TODO T1: monitor de foco en la barra de estado

        // TODO T2: el botón «?» fuera del recorrido con Tab

        // TODO T3: Enter pasa al campo siguiente

        // TODO T5: mnemónicos de las etiquetas

        // TODO T6: título de la ventana según tenga el foco (ampliación)

        stage.setTitle(TITULO);
        stage.setScene(scene);
        stage.show();

        // TODO T2 (continuación, ver enunciado)
    }

    /** Comprueba los datos y, si son correctos, «vende» el billete. */
    private void comprar() {
        Control campo = primerCampoErroneo();
        // TODO T4: avisar y devolver el foco al campo erróneo
        Alert ok = new Alert(Alert.AlertType.INFORMATION,
                txtViajeros.getText() + " billete(s) a " + cmbDestino.getValue() + " para " + txtNombre.getText() + ".");
        ok.setHeaderText("Билет · Billete emitido");
        ok.initOwner(ventana);
        ok.getDialogPane().getStylesheets().addAll(ventana.getScene().getStylesheets());
        ok.showAndWait();
        limpiar();
    }

    // =========================================================
    // Métodos terminados: úsalos, no hace falta modificarlos
    // =========================================================

    /** Devuelve el primer campo con un dato incorrecto, o null si todos son correctos. */
    private Control primerCampoErroneo() {
        if (txtNombre.getText().isBlank()) {
            return txtNombre;
        }
        if (!txtDocumento.getText().trim().toUpperCase().matches("\\d{8}[A-Z]")) {
            return txtDocumento;
        }
        if (cmbDestino.getValue() == null) {
            return cmbDestino;
        }
        if (!txtViajeros.getText().trim().matches("[1-6]")) {
            return txtViajeros;
        }
        return null;
    }

    /** Texto del aviso para un campo erróneo. */
    private String mensajeError(Control campo) {
        if (campo == txtNombre) {
            return "Escribe el nombre del viajero.";
        } else if (campo == txtDocumento) {
            return "El documento debe tener 8 cifras y una letra.";
        } else if (campo == cmbDestino) {
            return "Elige un destino.";
        }
        return "El número de viajeros debe estar entre 1 y 6.";
    }

    /** Muestra un aviso modal y espera a que se cierre. */
    private void avisar(String mensaje) {
        Alert aviso = new Alert(Alert.AlertType.WARNING, mensaje);
        aviso.setHeaderText("Revisa los datos");
        aviso.initOwner(ventana);
        aviso.getDialogPane().getStylesheets().addAll(ventana.getScene().getStylesheets());
        aviso.showAndWait();
    }

    /** Describe un nodo para el monitor de foco: «txtNombre (TextField)», o «—» si es null. */
    private String describir(Node nodo) {
        if (nodo == null) {
            return "—";
        }
        String id = nodo.getId() != null ? nodo.getId() : "(sin id)";
        return id + " (" + nodo.getClass().getSimpleName() + ")";
    }

    private void mostrarAyuda() {
        Alert ayuda = new Alert(Alert.AlertType.INFORMATION,
                "Tab / Mayús+Tab: campo siguiente / anterior\n"
                + "Enter: campo siguiente (en Viajeros, comprar)\n"
                + "Alt + letra subrayada: ir a ese campo");
        ayuda.setHeaderText("Teclado");
        ayuda.initOwner(ventana);
        ayuda.getDialogPane().getStylesheets().addAll(ventana.getScene().getStylesheets());
        ayuda.showAndWait();
    }

    private void limpiar() {
        txtNombre.clear();
        txtDocumento.clear();
        cmbDestino.setValue(null);
        txtViajeros.clear();
        txtNombre.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
