package com.luisgomezsystems.analizador;

// Clase que representa el resultado del análisis sintáctico
public class ParseResult {

    // Variable que indica si la cadena es válida (true) o no (false)
    private final boolean valido;

    // Mensaje corto que se mostrará al usuario
    private final String mensaje;

    // Texto con el detalle completo del análisis paso por paso
    private final String detalle;

    // Constructor: se ejecuta cuando se crea un objeto ParseResult
    public ParseResult(boolean valido, String mensaje, String detalle) {

        // Guarda si la cadena es válida o no
        this.valido = valido;

        // Guarda el mensaje principal
        this.mensaje = mensaje;

        // Guarda el detalle del análisis
        this.detalle = detalle;
    }

    // Método que devuelve si la cadena es válida
    public boolean isValido() {
        return valido;
    }

    // Método que devuelve el mensaje principal
    public String getMensaje() {
        return mensaje;
    }

    // Método que devuelve el detalle del análisis
    public String getDetalle() {
        return detalle;
    }
}