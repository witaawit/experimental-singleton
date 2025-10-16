package com.example.dependencyinjectionapp.db;

import org.springframework.stereotype.Component;

@Component // Menandakan kelas ini sebagai Spring bean
public class DatabaseManager {

    public DatabaseManager() {
        System.out.println("DI DatabaseManager instance created by Spring.");
    }

    public String executeQuery(String query) {
        return "Executing query: " + query;
    }
}