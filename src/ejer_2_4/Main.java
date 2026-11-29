package ejer_2_4;

import javafx.application.Application;
import javafx.geometry.Point2D;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

/** B2.4 — Bolas interactivas: eventos de ratón y de teclado. */
public class Main extends Application {

    private final Pane zona = new Pane();
    private final Label lblRaton = new Label("Ratón: —");
    private final Label lblBolas = new Label();

    @Override
    public void start(Stage stage) {
        Label instrucciones = new Label("Clic: crear bola · Clic en una bola: cambiar su color · "
                + "Clic derecho en una bola: eliminarla · Arrastrar: mover · C: cambiar colores · "
                + "Supr: borrar todo");
        instrucciones.getStyleClass().add("instrucciones");
        instrucciones.setWrapText(true);

        zona.setId("zona");
        zona.getStyleClass().add("zona");
        zona.setPrefSize(640, 420);

        Button btnBorrar = new Button("Borrar todo");
        btnBorrar.setId("btnBorrar");
        btnBorrar.setOnAction(e -> borrarTodo());
        lblRaton.setId("lblRaton");
        lblBolas.setId("lblBolas");
        Region espacio = new Region();
        HBox.setHgrow(espacio, Priority.ALWAYS);
        HBox barra = new HBox(20, lblRaton, lblBolas, espacio, btnBorrar);
        barra.getStyleClass().add("barra-estado");
        barra.setAlignment(Pos.CENTER_LEFT);

        BorderPane raiz = new BorderPane(zona);
        raiz.setTop(instrucciones);
        raiz.setBottom(barra);

        Scene scene = new Scene(raiz);
        scene.getStylesheets().add(getClass().getResource("bolas.css").toExternalForm());

        // TODO T1: crear bolas con un clic y mostrar la posición del ratón
        zona.setOnMouseClicked(e -> {                                                       // Registra los clics que llegan a la zona.
            if (e.getButton() == MouseButton.PRIMARY && e.getTarget() == zona) {            // Solo crea bolas con clic izquierdo en el fondo.
                crearBola(e.getX(), e.getY());                                              // Crea una bola donde se hizo clic.
            }
        });                                                                                 // Termina el manejador de clics de la zona.

        zona.setOnMouseMoved(e -> {                                                         // Actualiza la posición cuando se mueve el ratón.
            Point2D punto = zona.sceneToLocal(e.getSceneX(), e.getSceneY());                // Convierte las coordenadas de pantalla a coordenadas de la zona.
            lblRaton.setText("Ratón: " + (int) punto.getX() + ", " + (int) punto.getY());   // Muestra la posición como números enteros.
        });                                                                                 // Termina el manejador de movimiento del ratón.

        
        // TODO T4: teclas C cambia todas de color y Supr borra todas

        scene.setOnKeyPressed(e -> {                        // Detecta una tecla pulsada en la ventana.
            if (e.getCode() == KeyCode.C) {                 // Comprueba si es la tecla C.
                for (Node nodo : zona.getChildren()) {      // Recorre todas las bolas.
                    ((Bola) nodo).colorAleatorio();         // Cambia el color de cada bola.
                }
            } else if (e.getCode() == KeyCode.DELETE) {     // Comprueba si es la tecla Supr.
            borrarTodo();                                   // Elimina todas las bolas.
            }
        });


        actualizar();
        stage.setTitle("B2.4 — Bolas interactivas");
        stage.setScene(scene);
        stage.show();
    }

    /** Crea una bola en (x, y), le asigna sus manejadores y la añade a la zona. */
    private void crearBola(double x, double y) {
        Bola bola = new Bola(x, y);

        // TODO T2: clic en una bola (cambiar color o eliminar)
        bola.setOnMouseClicked(e -> {                               // Registra los clics hechos sobre esta bola.
            if (e.getButton() == MouseButton.PRIMARY) {             // Comprueba si el clic es izquierdo.
                bola.colorAleatorio();;                             // Cambia el color de la bola.
            } else if (e.getButton() == MouseButton.SECONDARY) {    // Comprueba si el clic es derecho.
                zona.getChildren().remove(bola);                    // Elimina esta bola de la zona.
                actualizar();                                       // Actualiza el contador después de eliminarla.
            }                                                       // Termina la selección del botón del ratón.
                e.consume();                                        // Evita que el clic de la bola llegue al manejador del fondo.
        });                                                         // Termina el manejador de clics de la bola.

        // TODO T3: arrastrar la bola
        
        double[] inicioArrastre = new double[4];                                        // Guarda la posición inicial del ratón y de la bola.
        bola.setOnMousePressed(e -> {                                                   // Registra dónde empieza el arrastre.
            inicioArrastre[0] = e.getSceneX();                                          // Guarda la coordenada X inicial del ratón.
            inicioArrastre[1] = e.getSceneY();                                          // Guarda la coordenada Y inicial del ratón.
            inicioArrastre[2] = bola.getTranslateX();                                   // Guarda el desplazamiento X inicial de la bola.
            inicioArrastre[3] = bola.getTranslateY();                                   // Guarda el desplazamiento Y inicial de la bola.
            e.consume();                                                                // Evita que el evento interfiera con otros manejadores.
        });                                                                             // Termina el manejador de inicio del arrastre.
            bola.setOnMouseDragged(e -> {                                               // Registra el movimiento de la bola mientras se arrastra.
            bola.setTranslateX(inicioArrastre[2] + e.getSceneX() - inicioArrastre[0]);  // Mueve la bola según el desplazamiento horizontal del ratón.
            bola.setTranslateY(inicioArrastre[3] + e.getSceneY() - inicioArrastre[1]);  // Mueve la bola según el desplazamiento vertical del ratón.
            e.consume();                                                                // Indica que el evento de arrastre ya se ha procesado.
        });                                                                             // Termina el manejador del arrastre.

            zona.getChildren().add(bola);
            actualizar();
    }

    /** Elimina todas las bolas. */
    private void borrarTodo() {
        zona.getChildren().clear();
        actualizar();
    }

    /** Actualiza el contador de bolas de la barra de estado. */
    private void actualizar() {
        lblBolas.setText("Bolas: " + zona.getChildren().size());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
