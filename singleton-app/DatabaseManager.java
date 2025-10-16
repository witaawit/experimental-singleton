package com.example.singletonapp.db;

// Singleton dengan double-checked locking untuk memastikan thread-safety
public class DatabaseManager {
    // volatile memastikan perubahan terlihat oleh semua thread
    private static volatile DatabaseManager instance;

    private DatabaseManager() {
        // Konstruktor privat untuk mencegah instansiasi dari luar
        System.out.println("Singleton DatabaseManager instance created.");
    }

    // Titik akses global statis, sumber dari tight coupling
    public static DatabaseManager getInstance() {
        if (instance == null) {
            synchronized (DatabaseManager.class) {
                if (instance == null) {
                    instance = new DatabaseManager();
                }
            }
        }
        return instance;
    }

    // Metode untuk simulasi operasi database
    public String executeQuery(String query) {
        return "Executing query: " + query;
    }
}