package com.api.config;

public class ConfigReader {

    public static String getUsername() {
        return getEnv("API_USERNAME");
    }

    public static String getPassword() {
        return getEnv("API_PASSWORD");
    }

    public static String getEmail() {
        return getEnv("API_EMAIL");
    }

    private static String getEnv(String key) {
        String value = System.getenv(key);

        if (value == null || value.isEmpty()) {
            throw new IllegalStateException(
                    "Missing environment variable: " + key
            );
        }

        return value;
    }
}