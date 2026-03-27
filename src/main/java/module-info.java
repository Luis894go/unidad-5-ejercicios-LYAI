module com.luisgomezsystems.analizadorsintactico {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.luisgomezsystems.analizador to javafx.fxml;
    exports com.luisgomezsystems.analizador;
}
