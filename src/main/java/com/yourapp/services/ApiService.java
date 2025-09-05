package com.yourapp.services;

import java.net.HttpURLConnection;
import java.net.URL;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ApiService {
    private static final String BASE_URL = "http://localhost:8082/api";

    public static String sendGetRequest(String endpoint) {
        try {
            URL url = new URL(BASE_URL + endpoint);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            int responseCode = connection.getResponseCode();
            System.out.println("API Call: " + endpoint + " -> Code: " + responseCode);
            
            if (responseCode == HttpURLConnection.HTTP_OK) {
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String inputLine;
                StringBuilder response = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();
                return response.toString();
            }
        } catch (Exception e) {
            System.out.println("Error in API call: " + e.getMessage());
        }
        return null;
    }

    public static String sendPostRequest(String endpoint, String jsonBody) {
        try {
            URL url = new URL(BASE_URL + endpoint);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setDoOutput(true);
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            // Send request body
            try (OutputStream os = connection.getOutputStream()) {
                byte[] input = jsonBody.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int responseCode = connection.getResponseCode();
            System.out.println("API Call: " + endpoint + " -> Code: " + responseCode);
            
            if (responseCode == HttpURLConnection.HTTP_OK) {
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String inputLine;
                StringBuilder response = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();
                return response.toString();
            }
        } catch (Exception e) {
            System.out.println("Error in API call: " + e.getMessage());
        }
        return null;
    }

    // Expense management methods
    public static String addExpense(String expenseJson) {
        return sendPostRequest("/expenses", expenseJson);
    }

    public static String getUserExpenses(String userId) {
        return sendGetRequest("/expenses/user/" + userId);
    }

    public static String deleteExpense(String expenseId) {
        try {
            URL url = new URL(BASE_URL + "/expenses/" + expenseId);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("DELETE");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);
            
            int responseCode = connection.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                return "Expense deleted successfully";
            }
        } catch (Exception e) {
            System.out.println("Error deleting expense: " + e.getMessage());
        }
        return null;
    }

    // User authentication methods
    public static String loginUser(String loginJson) {
        return sendPostRequest("/auth/login", loginJson);
    }

    public static String registerUser(String registerJson) {
        return sendPostRequest("/auth/register", registerJson);
    }

    public static String testConnection() {
        return sendGetRequest("/auth/test");
    }
}