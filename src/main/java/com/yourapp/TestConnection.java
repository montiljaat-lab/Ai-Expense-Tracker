package com.yourapp;

import com.yourapp.services.ApiService;

public class TestConnection {
    public static void main(String[] args) {
        System.out.println("=== Testing Backend Connection ===");
        
        // Test 1: Simple HTTP test
        System.out.println("\n1. Testing direct HTTP connection...");
        try {
            java.net.URL url = new java.net.URL("http://localhost:8080/api/auth/test");
            java.net.HttpURLConnection conn = (java.net.HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            int code = conn.getResponseCode();
            System.out.println("   HTTP Status: " + code + " " + (code == 200 ? "✓" : "✗"));
        } catch (Exception e) {
            System.out.println("   HTTP Error: " + e.getMessage());
        }
        
        // Test 2: Using ApiService
        System.out.println("\n2. Testing ApiService...");
        String response = ApiService.sendGetRequest("/auth/test");
        if (response != null) {
            System.out.println("   ApiService Response: " + response + " ✓");
        } else {
            System.out.println("   ApiService Failed ✗");
        }
        
        // Test 3: Test if backend is reachable
        System.out.println("\n3. Testing network connectivity...");
        try {
            Process p = java.lang.Runtime.getRuntime().exec("ping -n 1 localhost");
            int exitCode = p.waitFor();
            System.out.println("   Localhost reachable: " + (exitCode == 0 ? "✓" : "✗"));
        } catch (Exception e) {
            System.out.println("   Ping test failed");
        }
        
        System.out.println("\n=== Test Complete ===");
    }
}