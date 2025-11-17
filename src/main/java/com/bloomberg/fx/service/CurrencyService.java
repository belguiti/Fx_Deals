package com.bloomberg.fx.service;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

@Service
public class CurrencyService {
    private final Set<String> currencies = new HashSet<>();

    @PostConstruct
    public void loadCurrencies() {
        try {
            ClassPathResource res = new ClassPathResource("currencies.csv");
            try (BufferedReader br = new BufferedReader(new InputStreamReader(res.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String t = line.trim();
                    if (!t.isEmpty()) currencies.add(t.toUpperCase());
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to load currencies.csv", e);
        }
    }

    public boolean exists(String iso) {
        if (iso == null) return false;
        return currencies.contains(iso.toUpperCase());
    }
}
