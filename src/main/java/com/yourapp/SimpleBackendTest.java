package com.yourapp;

import java.net.HttpURLConnection;
import java.net.URL;

public class SimpleBackendTest {
    public static void main(String[] args) {
        System.out.println("Testing backend connection...");
        
        try {
            URL url = new URL("http://localhost:8080/api/auth/test");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);
            
            int responseCode = connection.getResponseCode();
            System.out.println("Response Code: " + responseCode);
            
            if (responseCode == 200) {
                System.out.println("SUCCESS: Backend is responding!");
            } else {
                System.out.println("ERROR: Backend returned code: " + responseCode);
            }
            
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
            System.out.println("Make sure backend is running on http://localhost:8080");
        }
    }
}