// Paquete donde se encuentra la clase principal
package com.luisgomezsystems.analizador;

// Importaciones necesarias de JavaFX
import javafx.application.Application; // Clase base para aplicaciones JavaFX
import javafx.fxml.FXMLLoader; // Sirve para cargar archivos FXML (interfaz gráfica)
import javafx.scene.Scene; // Representa el contenido de la ventana
import javafx.stage.Stage; // Representa la ventana principal

// Clase principal que inicia la aplicación
public class MainApplication extends Application {

    // Método que se ejecuta automáticamente al iniciar la app
    @Override
    public void start(Stage stage) throws Exception {

        // Carga el archivo FXML que contiene el diseño de la interfaz
        FXMLLoader loader = new FXMLLoader(
                MainApplication.class.getResource("main-view.fxml")
        );

        // Crea la escena (lo que se mostrará en la ventana)
        // 800 = ancho, 500 = alto
        Scene scene = new Scene(loader.load(), 800, 500);

        // Agrega el archivo CSS para aplicar estilos (colores, fuentes, diseño)
        scene.getStylesheets().add(
                MainApplication.class.getResource("styles.css").toExternalForm()
        );

        // Establece el título de la ventana
        stage.setTitle("Analizador Sintáctico ");

        // Define el tamaño mínimo de la ventana (para que no se haga muy pequeña)
        stage.setMinWidth(920);
        stage.setMinHeight(620);

        // Asigna la escena (interfaz) a la ventana
        stage.setScene(scene);

        // Muestra la ventana en pantalla
        stage.show();
    }

    // Método principal que lanza la aplicación JavaFX
    public static void main(String[] args) {
        launch(); // Inicia la ejecución del programa
    }
}