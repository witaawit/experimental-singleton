package com.example.dependencyinjectionapp.service;

import com.example.dependencyinjectionapp.db.DatabaseManager;
import org.springframework.stereotype.Service;

@Service
public class ItemService {

    // Ketergantungan pada abstraksi (interface bisa digunakan di sini)
    private final DatabaseManager dbManager;

    // Ketergantungan disuntikkan (injected) oleh Spring (Inversion of Control)
    public ItemService(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }

    public String getItem(Long id) {
        return dbManager.executeQuery("SELECT * FROM items WHERE id=" + id);
    }
}