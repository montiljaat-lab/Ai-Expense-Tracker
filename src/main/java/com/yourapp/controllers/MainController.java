package com.yourapp.controllers;

import com.yourapp.views.DashboardView;
import com.yourapp.views.LoginView;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainController {
    private Stage primaryStage;
    private String currentUserId;
    private Scene currentScene; // Add this field

    public MainController() {
        // Default constructor
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    // Show login screen
    public void showLogin() {
        LoginView loginView = new LoginView();
        Scene loginScene = loginView.getScene(this);
        setScene(loginScene);
        primaryStage.setTitle("AI Expense Tracker - Login");
    }

    // Show dashboard with username and userId
    public void showDashboard(String username, String userId) {
        this.currentUserId = userId;
        
        DashboardView dashboardView = new DashboardView();
        Scene dashboardScene = dashboardView.getScene(username, userId);
        setScene(dashboardScene);
        
        primaryStage.setTitle("AI Expense Tracker - Dashboard");
    }

    // Helper method to set the current scene
    private void setScene(Scene scene) {
        this.currentScene = scene;
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Getters
    public String getCurrentUserId() {
        return currentUserId;
    }

    public Stage getPrimaryStage() {
        return primaryStage;
    }

    public Scene getCurrentScene() {
        return currentScene;
    }
}