package com.yourapp.views;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class RegisterView {
    private TextField usernameField;
    private TextField emailField;
    private PasswordField passwordField;
    private PasswordField confirmPasswordField;
    private ComboBox<String> currencyComboBox;
    private Button registerButton;
    private Button backButton;
    private Button avatarSelectButton;
    private Label messageLabel;
    private ImageView avatarView;
    private File avatarFile;
    
    public Scene getScene(Stage primaryStage) {
        // Create main container with background
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #667eea, #764ba2);");
        
        // Create scrollable content container
        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        
        VBox mainContainer = new VBox(20);
        mainContainer.setAlignment(Pos.TOP_CENTER);
        mainContainer.setPadding(new Insets(40, 50, 40, 50));
        mainContainer.setMaxWidth(500);
        mainContainer.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 15, 0, 0, 0);");
        
        Text scenetitle = new Text("Create Your Account");
        scenetitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        scenetitle.setFill(Color.web("#333333"));
        
        // Avatar selection
        VBox avatarBox = new VBox(10);
        avatarBox.setAlignment(Pos.CENTER);
        
        // Avatar display
        Circle clip = new Circle(50);
        avatarView = new ImageView();
        avatarView.setFitWidth(100);
        avatarView.setFitHeight(100);
        avatarView.setClip(clip);
        avatarView.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 0);");
        
        // Set default avatar (simple colored circle)
        avatarView.setStyle("-fx-background-color: #667eea; -fx-shape: 'M50,0 A50,50 0 1,1 50,100 A50,50 0 1,1 50,0';");
        
        avatarSelectButton = new Button("Choose Profile Picture");
        avatarSelectButton.setStyle("-fx-background-color: #667eea; -fx-text-fill: white; -fx-background-radius: 5;");
        avatarSelectButton.setOnAction(e -> selectAvatar(primaryStage));
        
        avatarBox.getChildren().addAll(avatarView, avatarSelectButton);
        
        // Registration form
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(20, 0, 20, 0));
        
        Label usernameLabel = new Label("Username:");
        usernameLabel.setStyle("-fx-text-fill: #444; -fx-font-weight: bold;");
        grid.add(usernameLabel, 0, 0);
        
        usernameField = new TextField();
        usernameField.setPromptText("Choose a username");
        usernameField.setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-padding: 10;");
        usernameField.setPrefWidth(250);
        grid.add(usernameField, 1, 0);
        
        Label emailLabel = new Label("Email:");
        emailLabel.setStyle("-fx-text-fill: #444; -fx-font-weight: bold;");
        grid.add(emailLabel, 0, 1);
        
        emailField = new TextField();
        emailField.setPromptText("Your email address");
        emailField.setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-padding: 10;");
        grid.add(emailField, 1, 1);
        
        Label passwordLabel = new Label("Password:");
        passwordLabel.setStyle("-fx-text-fill: #444; -fx-font-weight: bold;");
        grid.add(passwordLabel, 0, 2);
        
        passwordField = new PasswordField();
        passwordField.setPromptText("Create a password");
        passwordField.setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-padding: 10;");
        grid.add(passwordField, 1, 2);
        
        Label confirmPasswordLabel = new Label("Confirm Password:");
        confirmPasswordLabel.setStyle("-fx-text-fill: #444; -fx-font-weight: bold;");
        grid.add(confirmPasswordLabel, 0, 3);
        
        confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm your password");
        confirmPasswordField.setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-padding: 10;");
        grid.add(confirmPasswordField, 1, 3);
        
        Label currencyLabel = new Label("Currency:");
        currencyLabel.setStyle("-fx-text-fill: #444; -fx-font-weight: bold;");
        grid.add(currencyLabel, 0, 4);
        
        currencyComboBox = new ComboBox<>();
        currencyComboBox.getItems().addAll("USD - US Dollar", "EUR - Euro", "GBP - British Pound", 
                                          "JPY - Japanese Yen", "INR - Indian Rupee", "CAD - Canadian Dollar", 
                                          "AUD - Australian Dollar");
        currencyComboBox.setValue("USD - US Dollar");
        currencyComboBox.setStyle("-fx-background-radius: 5;");
        currencyComboBox.setPrefWidth(250);
        grid.add(currencyComboBox, 1, 4);
        
        // Buttons
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        
        backButton = new Button("Back to Login");
        backButton.setStyle("-fx-background-color: transparent; -fx-text-fill: #667eea; -fx-border-color: #667eea; -fx-border-radius: 5;");
        backButton.setPrefWidth(120);
        backButton.setPrefHeight(40);
        
        registerButton = new Button("Create Account");
        registerButton.setStyle("-fx-background-color: #667eea; -fx-text-fill: white; -fx-background-radius: 5;");
        registerButton.setPrefWidth(120);
        registerButton.setPrefHeight(40);
        
        buttonBox.getChildren().addAll(backButton, registerButton);
        
        messageLabel = new Label();
        messageLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
        
        // Add all components to main container
        mainContainer.getChildren().addAll(scenetitle, avatarBox, grid, buttonBox, messageLabel);
        
        // Set up scroll pane
        scrollPane.setContent(mainContainer);
        root.getChildren().add(scrollPane);
        
        return new Scene(root, 900, 700);
    }
    
    private void selectAvatar(Stage primaryStage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Profile Picture");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif")
        );
        
        File selectedFile = fileChooser.showOpenDialog(primaryStage);
        if (selectedFile != null) {
            avatarFile = selectedFile;
            try {
                Image image = new Image(selectedFile.toURI().toString());
                avatarView.setImage(image);
                messageLabel.setText("Avatar selected: " + selectedFile.getName());
            } catch (Exception e) {
                messageLabel.setText("Error loading image: " + e.getMessage());
            }
        }
    }
    
    // Getters for the UI components
    public TextField getUsernameField() { return usernameField; }
    public TextField getEmailField() { return emailField; }
    public PasswordField getPasswordField() { return passwordField; }
    public PasswordField getConfirmPasswordField() { return confirmPasswordField; }
    public ComboBox<String> getCurrencyComboBox() { return currencyComboBox; }
    public Button getRegisterButton() { return registerButton; }
    public Button getBackButton() { return backButton; }
    public Button getAvatarSelectButton() { return avatarSelectButton; }
    public Label getMessageLabel() { return messageLabel; }
    public File getAvatarFile() { return avatarFile; }
}