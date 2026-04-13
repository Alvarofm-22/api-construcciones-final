package com.api.reclamos.service;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.GmailScopes;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Component
public class GmailApiClient {

    private static final String APPLICATION_NAME = "API Reclamos";
    private static final JsonFactory JSON_FACTORY =
            JacksonFactory.getDefaultInstance();

    private static final List<String> SCOPES =
            List.of(GmailScopes.GMAIL_SEND);

    public Gmail getGmailService() {
        try {
            NetHttpTransport httpTransport =
                    GoogleNetHttpTransport.newTrustedTransport();

            Credential credential = getCredential(httpTransport);

            return new Gmail.Builder(
                    httpTransport,
                    JSON_FACTORY,
                    credential
            )
                    .setApplicationName(APPLICATION_NAME)
                    .build();

        } catch (Exception e) {
            throw new RuntimeException("Error inicializando Gmail API", e);
        }
    }

    private Credential getCredential(NetHttpTransport httpTransport)
            throws Exception {

        // 📌 Ruta del client_secret generado por ENV
        Path clientSecretPath = Paths.get(
                System.getenv().getOrDefault(
                        "GMAIL_CLIENT_SECRET_PATH",
                        "/tmp/google/client_secret.json"
                )
        );

        if (!Files.exists(clientSecretPath)) {
            throw new IllegalStateException(
                    "❌ client_secret.json no existe en disco"
            );
        }

        GoogleClientSecrets clientSecrets =
                GoogleClientSecrets.load(
                        JSON_FACTORY,
                        Files.newBufferedReader(clientSecretPath)
                );

        // 📌 Ruta del token
        Path tokensPath = Paths.get(
                System.getenv().getOrDefault(
                        "GMAIL_TOKENS_PATH",
                        "/tmp/tokens"
                )
        );

        FileDataStoreFactory dataStoreFactory =
                new FileDataStoreFactory(tokensPath.toFile());

        // 📌 Flow SIN navegador
        GoogleAuthorizationCodeFlow flow =
                new GoogleAuthorizationCodeFlow.Builder(
                        httpTransport,
                        JSON_FACTORY,
                        clientSecrets,
                        SCOPES
                )
                        .setDataStoreFactory(dataStoreFactory)
                        .setAccessType("offline")
                        .build();

        Credential credential = flow.loadCredential("user");

        if (credential == null) {
            throw new IllegalStateException(
                    "❌ No existe token Gmail. Genera el token en local primero."
            );
        }

        return credential;
    }
}
