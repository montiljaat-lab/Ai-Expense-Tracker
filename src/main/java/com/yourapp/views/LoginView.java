package com.yourapp.views;

import com.yourapp.controllers.MainController;
import com.yourapp.services.ApiService;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;

public class LoginView {
    private MainController mainController;

    public Scene getScene(MainController controller) {
        this.mainController = controller;
        
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setStyle("-fx-background-color: #f8f9fa;");

        Text title = new Text("AI Expense Tracker Login");
        title.setFont(Font.font("Arial", 20));
        grid.add(title, 0, 0, 2, 1);

        // Username field
        grid.add(new Label("Username:"), 0, 1);
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");
        grid.add(usernameField, 1, 1);

        // Password field
        grid.add(new Label("Password:"), 0, 2);
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");
        grid.add(passwordField, 1, 2);

        // Login button
        Button loginButton = new Button("Login");
        loginButton.setStyle("-fx-background-color: #667eea; -fx-text-fill: white;");
        grid.add(loginButton, 1, 3);

        // Register link
        Hyperlink registerLink = new Hyperlink("Don't have an account? Register");
        grid.add(registerLink, 1, 4);

        // Status message
        Label statusLabel = new Label();
        grid.add(statusLabel, 1, 5);

        // Login button action
        loginButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            if (username.isEmpty() || password.isEmpty()) {
                statusLabel.setText("Please enter both username and password");
                statusLabel.setStyle("-fx-text-fill: red;");
                return;
            }

            try {
                String loginJson = String.format("{\"username\":\"%s\",\"password\":\"%s\"}", 
                                               username, password);
                
                String response = ApiService.loginUser(loginJson);
                
                if (response != null) {
                    // Parse the response
                    ObjectMapper mapper = new ObjectMapper();
                    JsonNode jsonNode = mapper.readTree(response);
                    
                    if (jsonNode.has("error")) {
                        statusLabel.setText("Login failed: " + jsonNode.get("error").asText());
                        statusLabel.setStyle("-fx-text-fill: red;");
                    } else {
                        String userId = jsonNode.has("userId") ? jsonNode.get("userId").asText() : "1";
                        mainController.showDashboard(username, userId);
                    }
                } else {
                    statusLabel.setText("Login failed: No response from server");
                    statusLabel.setStyle("-fx-text-fill: red;");
                }
            } catch (Exception ex) {
                statusLabel.setText("Login error: " + ex.getMessage());
                statusLabel.setStyle("-fx-text-fill: red;");
            }
        });

        // Register link action
        registerLink.setOnAction(e -> {
            // You can implement register functionality here
            statusLabel.setText("Registration feature coming soon!");
            statusLabel.setStyle("-fx-text-fill: blue;");
        });

        return new Scene(grid, 400, 300);
    }
}