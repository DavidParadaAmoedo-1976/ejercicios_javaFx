package cajero;

import java.util.Optional;

import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;

/** Pantalla 2: menú de operaciones. */
public class PantallaMenu extends Pantalla {

    private final Label terminal = new Label();
    private final Button btnIngresar = new Button("1   Ingresar");
    private final Button btnRetirar = new Button("2   Retirar");
    private final Button btnSaldo = new Button("3   Saldo");
    private final Button btnCambiarPin = new Button("4   Cambiar PIN");
    private final Button btnSalir = new Button("5   Salir");

    public PantallaMenu(Main app, Banco banco) {
        super(app, banco);

        terminal.getStyleClass().add("terminal");
        terminal.setMaxWidth(Double.MAX_VALUE);
        terminal.setAlignment(Pos.CENTER);
        terminal.setText("BIENVENIDA/O, " + banco.getClienteActual().getNombre().toUpperCase()
                + "\nSELECCIONE UNA OPERACIÓN");

        btnIngresar.setId("btnIngresar");
        btnRetirar.setId("btnRetirar");
        btnSaldo.setId("btnSaldo");
        btnCambiarPin.setId("btnCambiarPin");
        btnSalir.setId("btnSalir");
        for (Button b : new Button[] { btnIngresar, btnRetirar, btnSaldo, btnCambiarPin, btnSalir }) {
            b.getStyleClass().add("boton-menu");
        }

        btnIngresar.setOnAction(e -> app.mostrar(new PantallaOperacion(app, banco, true)));
        btnRetirar.setOnAction(e -> app.mostrar(new PantallaOperacion(app, banco, false)));
        btnSaldo.setOnAction(e -> terminal.setText("SU SALDO ACTUAL ES "
                + Main.euros(banco.getSaldoActual()) + "\nSELECCIONE UNA OPERACIÓN"));
        btnCambiarPin.setOnAction(e -> cambiarPin());
        btnSalir.setOnAction(e -> {
            if (app.confirmar("¿Desea finalizar la sesión?")) {
                app.cerrarSesion();
            }
        });

        // TODO A3.1 — INICIO: Distribución del menú (apartado A3)
        //   Nombres que usan los tests:
        //   - contenedor de los cinco botones: id "menuOperaciones" y clase "menu-operaciones"
        //   - contenedor de terminal + botones: clase "formulario"
        //   - botones (ya creados): btnIngresar, btnRetirar, btnSaldo, btnCambiarPin, btnSalir
        //   Obligatorio: comentario // LAYOUT: con la justificación.

        GridPane menuOperaciones = new GridPane();
        menuOperaciones.setId("menuOperaciones");
        menuOperaciones.getStyleClass().add("menu-operaciones");

        ColumnConstraints columna1 = new ColumnConstraints();
        columna1.setPercentWidth(50);
        columna1.setHgrow(Priority.ALWAYS);

        ColumnConstraints columna2 = new ColumnConstraints();
        columna2.setPercentWidth(50);
        columna2.setHgrow(Priority.ALWAYS);

        menuOperaciones.getColumnConstraints().addAll(columna1, columna2);

        for (Button boton : new Button[] {
                btnIngresar, btnRetirar, btnSaldo, btnCambiarPin, btnSalir }) {
            boton.setMaxWidth(Double.MAX_VALUE);
            GridPane.setHgrow(boton, Priority.ALWAYS);
        }

        menuOperaciones.add(btnIngresar, 0, 0);
        menuOperaciones.add(btnRetirar, 1, 0);
        menuOperaciones.add(btnSaldo, 0, 1);
        menuOperaciones.add(btnCambiarPin, 1, 1);
        menuOperaciones.add(btnSalir, 0, 2, 2, 1);

        // LAYOUT: VBox coloca el terminal arriba y el menú debajo, con 20 px.
        VBox formulario = new VBox(20, terminal, menuOperaciones);
        formulario.getStyleClass().add("formulario");
        formulario.setFillWidth(true);
        formulario.setMaxWidth(450);
        formulario.setAlignment(Pos.TOP_CENTER);
        formulario.setMaxHeight(javafx.scene.layout.Region.USE_PREF_SIZE);

        setMaxWidth(Double.MAX_VALUE);
        setCenter(formulario);
        // TODO A3.1 — FIN

        // TODO C2.1 — INICIO: Teclas del menú (apartado C2)
        //   Se comprueba: DIGIT1..DIGIT5 y NUMPAD1..NUMPAD5 tienen el mismo efecto que
        //   btnIngresar, btnRetirar, btnSaldo, btnCambiarPin y btnSalir; Enter, el del botón con el foco.

        addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            Button boton = switch (e.getCode()) {
                case DIGIT1, NUMPAD1 -> btnIngresar;
                case DIGIT2, NUMPAD2 -> btnRetirar;
                case DIGIT3, NUMPAD3 -> btnSaldo;
                case DIGIT4, NUMPAD4 -> btnCambiarPin;
                case DIGIT5, NUMPAD5 -> btnSalir;
                case ENTER -> botonConFoco();
                default -> null;
            };

            if (boton != null) {
                e.consume();
                boton.fire();
            }
        });
    
        // TODO C2.1 — FIN

    }


    /** Abre el diálogo de cambio de PIN y aplica el resultado. */
    private void cambiarPin() {
        // Abre el diálogo y, si devuelve un PIN, lo cambia en el banco (TERMINADO)
        DialogoCambioPin dialogo = new DialogoCambioPin(app.getVentana(), banco);
        Optional<String> nuevo = dialogo.showAndWait();
        if (nuevo.isPresent()) {
            banco.cambiarPin(nuevo.get());
            app.alerta(Alert.AlertType.INFORMATION, "PIN cambiado",
                    "Su nuevo PIN ya está activo. No lo comparta con nadie.");
        }
        btnCambiarPin.requestFocus();
    }

    @Override
    public void enfocar() {
        // TODO D1.4 — INICIO: Foco inicial del menú (apartado D1)
        //   Se comprueba: foco en btnIngresar.
        btnIngresar.requestFocus();

        // TODO D1.4 — FIN
    }

    @Override
    public String ayuda() {
        return "Pulse el número de la operación (1 a 5) o muévase con las flechas o Tab "
                + "y pulse Enter.\n\n1 Ingresar · 2 Retirar · 3 Saldo · 4 Cambiar PIN · 5 Salir\n"
                + "Ctrl + / Ctrl −: tamaño de letra   ·   F2: grafo de escena";
    }

    private Button botonConFoco() {
    for (Button b : new Button[] {
            btnIngresar, btnRetirar, btnSaldo, btnCambiarPin, btnSalir }) {
        if (b.isFocused()) {
            return b;
        }
    }
    return null;
    }
}
