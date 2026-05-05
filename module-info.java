module com.example.finalproject {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires jdk.dynalink;
    requires jdk.compiler;
    requires java.desktop;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;
    requires java.sql;

    opens com.example.finalproject to javafx.fxml;
    exports com.example.finalproject;


    opens com.example.finalproject.gameClasses to com.fasterxml.jackson.databind;


}