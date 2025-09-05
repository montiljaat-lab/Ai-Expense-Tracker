module com.yourapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind;
    requires org.apache.httpcomponents.httpclient;
    
    opens com.yourapp to javafx.fxml;
    opens com.yourapp.controllers to javafx.fxml;
    opens com.yourapp.views to javafx.fxml;
    opens com.yourapp.services to javafx.fxml;
    
    exports com.yourapp;
    exports com.yourapp.controllers;
    exports com.yourapp.views;
    exports com.yourapp.services;
}