package com.ecommerce.test.utils;

import java.io.*;
import java.util.Properties;

public class CredentialsManager {
    private static final String CREDENTIALS_FILE = "src/test/resources/last_signup.properties";
    
    public static void saveCredentials(String email, String password, String name) {
        Properties props = new Properties();
        props.setProperty("email", email);
        props.setProperty("password", password);
        props.setProperty("name", name);
        props.setProperty("timestamp", String.valueOf(System.currentTimeMillis()));
        
        try (FileOutputStream fos = new FileOutputStream(CREDENTIALS_FILE)) {
            props.store(fos, "Last successful signup credentials");
            System.out.println("✓ Credentials saved for future login tests");
        } catch (IOException e) {
            System.err.println("Failed to save credentials: " + e.getMessage());
        }
    }
    
    public static Properties loadCredentials() {
        Properties props = new Properties();
        File credFile = new File(CREDENTIALS_FILE);
        
        if (!credFile.exists()) {
            return null;
        }
        
        try (FileInputStream fis = new FileInputStream(CREDENTIALS_FILE)) {
            props.load(fis);
            return props;
        } catch (IOException e) {
            System.err.println("Failed to load credentials: " + e.getMessage());
            return null;
        }
    }
    
    public static String getEmail() {
        Properties props = loadCredentials();
        return props != null ? props.getProperty("email") : null;
    }
    
    public static String getPassword() {
        Properties props = loadCredentials();
        return props != null ? props.getProperty("password") : null;
    }
    
    public static boolean hasValidCredentials() {
        return loadCredentials() != null;
    }
}
