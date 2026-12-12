module com.example.logbook.personpedia {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.logbook to javafx.fxml;
    exports com.example.logbook;
}