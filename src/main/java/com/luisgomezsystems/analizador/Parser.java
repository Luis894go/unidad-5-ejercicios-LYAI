package com.luisgomezsystems.analizador;

// Clase que realiza el análisis sintáctico de la cadena
public class Parser {

    // Guarda la cadena de entrada que se va a analizar
    private String input;

    // Guarda la posición actual del carácter que se está leyendo
    private int pos;

    // Guarda paso a paso el procedimiento del análisis
    private StringBuilder pasos;

    // Método principal que recibe la cadena y devuelve el resultado del análisis
    public ParseResult analizar(String cadena) {

        // Elimina espacios en blanco y agrega el símbolo $ al final
        // El $ representa el fin de la cadena
        input = cadena.replaceAll("\\s+", "") + "$";

        // Inicia desde la primera posición
        pos = 0;

        // Inicializa el registro de pasos
        pasos = new StringBuilder();

        try {
            // Agrega información inicial al detalle del análisis
            pasos.append("ANALIZADOR SINTÁCTICO LL(1)\n")
                    .append("====================================\n")
                    .append("Gramática usada:\n")
                    .append("E  -> T E'\n")
                    .append("E' -> + T E' | ε\n")
                    .append("T  -> F T'\n")
                    .append("T' -> * F T' | ε\n")
                    .append("F  -> ( E ) | id\n\n")
                    .append("Cadena analizada: ").append(cadena).append("\n\n");

            // Empieza el análisis desde el símbolo inicial de la gramática: E
            E();

            // Si al terminar aún quedan símbolos sin analizar, es error
            if (actual() != '$') {
                throw new RuntimeException("Símbolo inesperado: '" + actual() + "'");
            }

            // Si todo salió bien, se acepta la cadena
            pasos.append("\nResultado final: cadena aceptada por el analizador.");

            return new ParseResult(true, "Cadena sintácticamente correcta", pasos.toString());

        } catch (RuntimeException e) {
            // Si ocurre un error, se registra en el detalle
            pasos.append("\nResultado final: error sintáctico.\n")
                    .append("Detalle: ").append(e.getMessage());

            return new ParseResult(false, "Cadena sintácticamente incorrecta", pasos.toString());
        }
    }

    // Regla de la gramática:
    // E -> T E'
    private void E() {
        pasos.append("E -> T E'\n");
        T();   // Analiza T
        Ep();  // Analiza E'
    }

    // Regla de la gramática:
    // E' -> + T E' | ε
    private void Ep() {
        if (actual() == '+') {
            pasos.append("E' -> + T E'\n");
            consumir('+'); // Consume el símbolo +
            T();           // Analiza T
            Ep();          // Vuelve a analizar E'
        } else {
            // ε significa vacío, o sea, no hay nada más que analizar aquí
            pasos.append("E' -> ε\n");
        }
    }

    // Regla de la gramática:
    // T -> F T'
    private void T() {
        pasos.append("T -> F T'\n");
        F();   // Analiza F
        Tp();  // Analiza T'
    }

    // Regla de la gramática:
    // T' -> * F T' | ε
    private void Tp() {
        if (actual() == '*') {
            pasos.append("T' -> * F T'\n");
            consumir('*'); // Consume el símbolo *
            F();           // Analiza F
            Tp();          // Vuelve a analizar T'
        } else {
            // ε significa vacío
            pasos.append("T' -> ε\n");
        }
    }

    // Regla de la gramática:
    // F -> ( E ) | id
    private void F() {
        // Si el carácter actual es una letra, se toma como identificador
        if (Character.isLetter(actual())) {
            pasos.append("F -> id (se leyó '").append(actual()).append("')\n");
            pos++; // Avanza a la siguiente posición

            // Si encuentra un paréntesis izquierdo, analiza una expresión dentro
        } else if (actual() == '(') {
            pasos.append("F -> ( E )\n");
            consumir('('); // Consume '('
            E();           // Analiza lo que está dentro del paréntesis
            consumir(')'); // Consume ')'

            // Si no encuentra letra ni paréntesis, entonces hay error
        } else {
            throw new RuntimeException("Se esperaba una letra o '(', pero se encontró '" + actual() + "'");
        }
    }

    // Devuelve el carácter actual que se está leyendo
    private char actual() {
        return input.charAt(pos);
    }

    // Verifica si el carácter actual coincide con el esperado
    // Si coincide, avanza; si no, lanza error
    private void consumir(char esperado) {
        if (actual() == esperado) {
            pos++;
        } else {
            throw new RuntimeException("Se esperaba '" + esperado + "', pero se encontró '" + actual() + "'");
        }
    }
}