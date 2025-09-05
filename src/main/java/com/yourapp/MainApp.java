package com.yourapp;

import com.yourapp.controllers.MainController;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {
    private MainController mainController;

    @Override
    public void start(Stage primaryStage) {
        try {
            mainController = new MainController();
            mainController.setPrimaryStage(primaryStage);
            
            // Set stage properties
            primaryStage.setTitle("AI Expense Tracker");
            primaryStage.setWidth(1000);
            primaryStage.setHeight(700);
            primaryStage.setResizable(true);
            
            // Show login screen first
            mainController.showLogin();
        } catch (Exception e) {
            System.err.println("Error starting application: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        try {
            launch(args);
        } catch (Exception e) {
            System.err.println("Fatal error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}