
    package com.yourapp.views;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.chart.*;
import com.yourapp.services.ApiService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.HashMap;
import java.util.Map;

public class DashboardView {
    private Label welcomeLabel;
    private Button logoutButton;
    private TabPane tabPane;
    private String currentUserId;
    
    public Scene getScene(String username, String userId) {
        this.currentUserId = userId;
        
        // Main border pane layout
        BorderPane borderPane = new BorderPane();
        
        // Top section with welcome and logout
        HBox topBox = new HBox();
        topBox.setPadding(new Insets(15, 12, 15, 12));
        topBox.setSpacing(10);
        topBox.setStyle("-fx-background-color: #667eea;");
        
        welcomeLabel = new Label("Welcome, " + username + "!");
        welcomeLabel.setFont(Font.font("Arial", 20));
        welcomeLabel.setStyle("-fx-text-fill: white;");
        
        logoutButton = new Button("Logout");
        logoutButton.setStyle("-fx-background-color: white; -fx-text-fill: #667eea; -fx-background-radius: 5;");
        logoutButton.setPrefSize(100, 20);
        
        // Push logout button to the right
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        topBox.getChildren().addAll(welcomeLabel, spacer, logoutButton);
        borderPane.setTop(topBox);
        
        // Tab pane for different sections
        tabPane = new TabPane();
        
        // Dashboard Tab
        Tab dashboardTab = new Tab("Dashboard");
        dashboardTab.setClosable(false);
        dashboardTab.setContent(createDashboardContent());
        
        // Add Expense Tab
        Tab addExpenseTab = new Tab("Add Expense");
        addExpenseTab.setClosable(false);
        addExpenseTab.setContent(createAddExpenseContent());
        
        // Expenses List Tab
        Tab expensesTab = new Tab("My Expenses");
        expensesTab.setClosable(false);
        expensesTab.setContent(createExpensesContent());
        
        // Reports Tab
        Tab reportsTab = new Tab("Reports");
        reportsTab.setClosable(false);
        reportsTab.setContent(createReportsContent());
        
        // AI Insights Tab
        Tab aiTab = new Tab("AI Insights");
        aiTab.setClosable(false);
        aiTab.setContent(createAIContent());
        
        tabPane.getTabs().addAll(dashboardTab, addExpenseTab, expensesTab, reportsTab, aiTab);
        borderPane.setCenter(tabPane);
        
        return new Scene(borderPane, 1000, 700);
    }
    
    private VBox createDashboardContent() {
        VBox vbox = new VBox(20);
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: #f8f9fa;");
        
        // Load expenses data
        loadExpensesData();
        
        // Summary cards
        HBox summaryBox = new HBox(20);
        summaryBox.getChildren().addAll(
            createSummaryCard("Monthly Budget", "$2,000", "#28a745"),
            createSummaryCard("Total Spent", "$1,200", "#dc3545"),
            createSummaryCard("Remaining", "$800", "#17a2b8"),
            createSummaryCard("Savings", "$300", "#ffc107")
        );
        
        // Expense distribution
        Text chartTitle = new Text("Expense Distribution");
        chartTitle.setFont(Font.font("Arial", 16));
        
        PieChart pieChart = new PieChart();
        pieChart.setData(getChartData());
        pieChart.setTitle("Monthly Expenses");
        pieChart.setLabelsVisible(true);
        pieChart.setPrefSize(400, 300);
        
        // Recent expenses
        Text recentTitle = new Text("Recent Expenses");
        recentTitle.setFont(Font.font("Arial", 16));
        
        VBox recentBox = new VBox(5);
        recentBox.setPadding(new Insets(15));
        recentBox.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 0);");
        
        Text expense1 = new Text("📝 Aug 30: Groceries - $85.00");
        Text expense2 = new Text("📝 Aug 28: Gasoline - $45.00");
        Text expense3 = new Text("📝 Aug 25: Netflix - $15.99");
        Text expense4 = new Text("📝 Aug 22: Electricity - $120.00");
        
        expense1.setStyle("-fx-font-size: 14px; -fx-fill: #333;");
        expense2.setStyle("-fx-font-size: 14px; -fx-fill: #333;");
        expense3.setStyle("-fx-font-size: 14px; -fx-fill: #333;");
        expense4.setStyle("-fx-font-size: 14px; -fx-fill: #333;");
        
        recentBox.getChildren().addAll(expense1, expense2, expense3, expense4);
        
        vbox.getChildren().addAll(summaryBox, chartTitle, pieChart, recentTitle, recentBox);
        return vbox;
    }
    
    private void loadExpensesData() {
        new Thread(() -> {
            try {
                String response = ApiService.getUserExpenses(currentUserId);
                if (response != null) {
                    System.out.println("Expenses loaded: " + response);
                    // Parse JSON and update UI
                }
            } catch (Exception e) {
                System.out.println("Error loading expenses: " + e.getMessage());
            }
        }).start();
    }
    
    private VBox createSummaryCard(String title, String value, String color) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 0);");
        card.setPrefWidth(200);
        
        Text titleText = new Text(title);
        titleText.setStyle("-fx-fill: #666; -fx-font-size: 14px;");
        
        Text valueText = new Text(value);
        valueText.setStyle("-fx-fill: " + color + "; -fx-font-size: 24px; -fx-font-weight: bold;");
        
        card.getChildren().addAll(titleText, valueText);
        return card;
    }
    
    private ObservableList<PieChart.Data> getChartData() {
        return FXCollections.observableArrayList(
            new PieChart.Data("Food", 35),
            new PieChart.Data("Transport", 25),
            new PieChart.Data("Entertainment", 15),
            new PieChart.Data("Utilities", 20),
            new PieChart.Data("Other", 5)
        );
    }
    
    private GridPane createAddExpenseContent() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setStyle("-fx-background-color: #f8f9fa;");
        
        Text title = new Text("Add New Expense");
        title.setFont(Font.font("Arial", 16));
        grid.add(title, 0, 0, 2, 1);
        
        // Amount
        grid.add(new Label("Amount:"), 0, 1);
        TextField amountField = new TextField();
        amountField.setPromptText("0.00");
        grid.add(amountField, 1, 1);
        
        // Category
        grid.add(new Label("Category:"), 0, 2);
        ComboBox<String> categoryCombo = new ComboBox<>();
        categoryCombo.getItems().addAll("Food", "Transport", "Entertainment", "Utilities", "Rent", "Healthcare", "Other");
        grid.add(categoryCombo, 1, 2);
        
        // Description
        grid.add(new Label("Description:"), 0, 3);
        TextField descField = new TextField();
        descField.setPromptText("Brief description");
        grid.add(descField, 1, 3);
        
        // Date
        grid.add(new Label("Date:"), 0, 4);
        DatePicker datePicker = new DatePicker();
        grid.add(datePicker, 1, 4);
        
        // Currency
        grid.add(new Label("Currency:"), 0, 5);
        ComboBox<String> currencyCombo = new ComboBox<>();
        currencyCombo.getItems().addAll("USD", "EUR", "GBP", "INR", "JPY");
        currencyCombo.setValue("USD");
        grid.add(currencyCombo, 1, 5);
        
        // Add button
        Button addButton = new Button("Add Expense");
        addButton.setStyle("-fx-background-color: #667eea; -fx-text-fill: white;");
        
        // Add expense action
        addButton.setOnAction(e -> {
            String category = categoryCombo.getValue();
            String amount = amountField.getText();
            String description = descField.getText();
            String currency = currencyCombo.getValue();
            
            if (category == null || amount.isEmpty()) {
                showAlert("Error", "Please fill required fields: Category and Amount");
                return;
            }
            
            try {
                String jsonBody = String.format("{\"userId\":\"%s\",\"category\":\"%s\",\"amount\":%s,\"description\":\"%s\",\"currency\":\"%s\"}",
                                              currentUserId, category, amount, description, currency);
                
                String response = ApiService.addExpense(jsonBody);
                if (response != null) {
                    showAlert("Success", "Expense added successfully!");
                    amountField.clear();
                    descField.clear();
                } else {
                    showAlert("Error", "Failed to add expense");
                }
            } catch (Exception ex) {
                showAlert("Error", "Error: " + ex.getMessage());
            }
        });
        
        grid.add(addButton, 1, 6);
        
        return grid;
    }
    
    private VBox createExpensesContent() {
        VBox vbox = new VBox(20);
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: #f8f9fa;");
        
        Text title = new Text("My Expenses");
        title.setFont(Font.font("Arial", 16));
        
        // Expenses table
        TableView<Map<String, String>> expensesTable = new TableView<>();
        
        TableColumn<Map<String, String>, String> dateCol = new TableColumn<>("Date");
        TableColumn<Map<String, String>, String> categoryCol = new TableColumn<>("Category");
        TableColumn<Map<String, String>, String> amountCol = new TableColumn<>("Amount");
        TableColumn<Map<String, String>, String> descCol = new TableColumn<>("Description");
        
        expensesTable.getColumns().addAll(dateCol, categoryCol, amountCol, descCol);
        expensesTable.setPrefHeight(400);
        
        // Load expenses button
        Button loadButton = new Button("Load My Expenses");
        loadButton.setOnAction(e -> loadExpensesIntoTable(expensesTable));
        
        vbox.getChildren().addAll(title, loadButton, expensesTable);
        return vbox;
    }
    
    private void loadExpensesIntoTable(TableView<Map<String, String>> table) {
        new Thread(() -> {
            try {
                String response = ApiService.getUserExpenses(currentUserId);
                if (response != null) {
                    // Parse JSON and populate table
                    System.out.println("Expenses data: " + response);
                    // Add your JSON parsing logic here
                }
            } catch (Exception e) {
                System.out.println("Error loading expenses: " + e.getMessage());
            }
        }).start();
    }
    
    private VBox createReportsContent() {
        VBox vbox = new VBox(20);
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: #f8f9fa;");
        
        Text title = new Text("Expense Reports & Analytics");
        title.setFont(Font.font("Arial", 16));
        
        Text comingSoon = new Text("📊 Detailed reports and analytics coming soon!\n\n" +
                                "• Monthly/Yearly reports\n" +
                                "• Category-wise analysis\n" +
                                "• Export to PDF/Excel\n" +
                                "• Spending trends and charts");
        comingSoon.setStyle("-fx-fill: #666; -fx-font-size: 14px;");
        
        vbox.getChildren().addAll(title, comingSoon);
        return vbox;
    }
    
    private VBox createAIContent() {
        VBox vbox = new VBox(20);
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: #f8f9fa;");
        
        Text title = new Text("AI Insights & Suggestions");
        title.setFont(Font.font("Arial", 16));
        
        TextArea aiSuggestions = new TextArea();
        aiSuggestions.setPrefRowCount(8);
        aiSuggestions.setText("🤖 AI-Powered Insights:\n\n" +
            "• You're spending 40% more on dining this month\n" +
            "• Suggested budget for Food: $400 (currently $560)\n" +
            "• Transportation costs decreased by 15% from last month ✓\n" +
            "• Projected monthly savings: $220 if current trends continue\n\n" +
            "💡 Smart Suggestions:\n" +
            "• Consider meal prepping to reduce food expenses\n" +
            "• Cancel unused subscriptions (saves ~$45/month)\n" +
            "• Use public transport 2x/week (saves ~$80/month)");
        aiSuggestions.setEditable(false);
        aiSuggestions.setStyle("-fx-font-size: 14px; -fx-background-color: white;");
        
        vbox.getChildren().addAll(title, aiSuggestions);
        return vbox;
    }
    
    private void showAlert(String title, String message) {
        javafx.application.Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        });
    }
    
    // Getters for UI components
    public Label getWelcomeLabel() { return welcomeLabel; }
    public Button getLogoutButton() { return logoutButton; }
    public TabPane getTabPane() { return tabPane; }
}