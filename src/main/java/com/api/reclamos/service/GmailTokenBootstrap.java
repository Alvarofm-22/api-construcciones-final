package com.api.reclamos.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;

//@Component
public class GmailTokenBootstrap {

    @PostConstruct
    public void init() {
        try {
            String base64 = System.getenv("GMAIL_TOKEN_BASE64");
            if (base64 == null || base64.isBlank()) {
                return;
            }

            Path dir = Paths.get(
                    System.getenv().getOrDefault(
                            "GMAIL_TOKENS_PATH",
                            "/tmp/tokens"
                    )
            );

            Files.createDirectories(dir);

            Path tokenFile = dir.resolve("StoredCredential");

            if (!Files.exists(tokenFile)) {
                byte[] decoded = Base64.getDecoder().decode(base64);
                Files.write(tokenFile, decoded);
            }

        } catch (Exception e) {
            throw new RuntimeException(
                    "Error inicializando token Gmail", e
            );
        }
    }
}
