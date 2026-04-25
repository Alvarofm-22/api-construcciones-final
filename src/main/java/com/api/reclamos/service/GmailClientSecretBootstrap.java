package com.api.reclamos.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;

//@Component
public class GmailClientSecretBootstrap {

    @PostConstruct
    public void init() {
        try {
            String base64 = System.getenv("GMAIL_CLIENT_SECRET_BASE64");
            if (base64 == null || base64.isBlank()) {
                return;
            }

            Path dir = Paths.get("/tmp/google");
            Files.createDirectories(dir);

            Path secretFile = dir.resolve("client_secret.json");

            if (!Files.exists(secretFile)) {
                byte[] decoded = Base64.getDecoder().decode(base64);
                Files.write(secretFile, decoded);
            }

        } catch (Exception e) {
            throw new RuntimeException(
                    "Error inicializando client_secret Gmail", e
            );
        }
    }
}
