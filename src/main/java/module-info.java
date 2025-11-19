module com.adanali.javafx.javafxwebbrowser {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;


    opens com.adanali.javafx.javafxwebbrowser to javafx.fxml;
    exports com.adanali.javafx.javafxwebbrowser;
}