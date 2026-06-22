package com.calc;

import java.util.ArrayList;
import java.util.List;

public class Log {

    private static final int MAX_ENTRIES = 5;
    private final List<String> entries = new ArrayList<>();

    public void register(String entry) {
        // Adiciona entrada ao log

        if (entries.size() >= MAX_ENTRIES) {
            entries.remove(0); // Remove a entrada mais antiga
        }
        entries.add(entry);
    }

    public void showHistory() {
        // Exibe o histórico de operações

        if (entries.isEmpty()) {
            System.out.println("Nenhuma operação registrada.");
        } else {
            System.out.println("\n=== Histórico de Operações ===");
            for (String entry : entries) {
                System.out.println(entry);
            }
        }
    }
}