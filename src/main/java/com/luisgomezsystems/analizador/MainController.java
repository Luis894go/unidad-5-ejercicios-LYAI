// Paquete donde está el controlador
package com.luisgomezsystems.analizador;

// Importaciones de JavaFX
import javafx.fxml.FXML; // Permite conectar el FXML con Java
import javafx.scene.control.Label; // Etiquetas de texto
import javafx.scene.control.TextArea; // Área grande de texto
import javafx.scene.control.TextField; // Campo de entrada

// Clase que controla la interfaz (FXML)
public class MainController {

    // Campo donde el usuario escribe la expresión
    @FXML
    private TextField txtEntrada;

    // Label donde se muestra el mensaje (correcto/incorrecto)
    @FXML
    private Label lblResultado;

    // Label que muestra el estado visual (VÁLIDA / INVÁLIDA)
    @FXML
    private Label lblEstado;

    // Área donde se muestra el detalle del análisis paso a paso
    @FXML
    private TextArea txtDetalle;

    // Objeto del parser (analizador sintáctico)
    private final Parser parser = new Parser();

    // Método que se ejecuta cuando se presiona el botón "Analizar"
    @FXML
    public void analizar() {

        // Envía la cadena al analizador sintáctico
        ParseResult resultado = parser.analizar(txtEntrada.getText());

        // Muestra el mensaje principal (correcta o incorrecta)
        lblResultado.setText(resultado.getMensaje());

        // Muestra el detalle del análisis
        txtDetalle.setText(resultado.getDetalle());

        // Limpia estilos anteriores (para evitar conflictos)
        lblEstado.getStyleClass().removeAll("estado-ok", "estado-error");

        // Si la cadena es válida
        if (resultado.isValido()) {
            lblEstado.setText("VÁLIDA"); // cambia texto
            lblEstado.getStyleClass().add("estado-ok"); // aplica estilo verde
        } else {
            // Si es inválida
            lblEstado.setText("INVÁLIDA"); // cambia texto
            lblEstado.getStyleClass().add("estado-error"); // aplica estilo rojo
        }
    }

    // Método para limpiar todos los campos
    @FXML
    public void limpiar() {

        // Borra la entrada
        txtEntrada.clear();

        // Reinicia el resultado
        lblResultado.setText("Esperando análisis...");

        // Reinicia el estado
        lblEstado.setText("SIN EVALUAR");

        // Quita estilos de estado
        lblEstado.getStyleClass().removeAll("estado-ok", "estado-error");

        // Limpia el detalle
        txtDetalle.clear();

        // Texto por defecto en el área de detalle
        txtDetalle.setText("Aquí aparecerá el procedimiento paso por paso del análisis.");

        // Coloca el cursor nuevamente en la entrada
        txtEntrada.requestFocus();
    }

    // Carga ejemplo correcto
    @FXML
    public void cargarEjemplo1() {
        txtEntrada.setText("a+b*c");
    }

    // Carga ejemplo correcto con paréntesis
    @FXML
    public void cargarEjemplo2() {
        txtEntrada.setText("(a+b)*c");
    }

    // Carga ejemplo incorrecto
    @FXML
    public void cargarEjemplo3() {
        txtEntrada.setText("a+*b");
    }
}
