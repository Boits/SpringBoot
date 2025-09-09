package org.example2.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DataCleanupScheduler {

    @Scheduled(fixedRate = 86400000) // Выполняется каждые 24 часа
    public void cleanupOldData() {
        // Логика очистки устаревших данных из базы данных
        System.out.println("Cleaning up old data...");
    }
}
