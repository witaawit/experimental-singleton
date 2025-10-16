package com.example.singletonapp.service;

import com.example.singletonapp.db.DatabaseManager;
import org.springframework.stereotype.Service;

@Service
public class ItemService {

    // Ketergantungan langsung (tight coupling) ke kelas konkret
    private final DatabaseManager dbManager;

    public ItemService() {
        // Memanggil metode statis global secara langsung
        this.dbManager = DatabaseManager.getInstance();
    }

    public String getItem(Long id) {
        return dbManager.executeQuery("SELECT * FROM items WHERE id=" + id);
    }
}