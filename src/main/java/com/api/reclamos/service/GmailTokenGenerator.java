package com.api.reclamos.service;

import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;

import java.io.InputStreamReader;
import java.nio.file.Path;
import java.util.List;

public class GmailTokenGenerator {

    private static final JacksonFactory JSON_FACTORY =
            JacksonFactory.getDefaultInstance();

    public static void main(String[] args) throws Exception {

        var httpTransport = GoogleNetHttpTransport.newTrustedTransport();

        // 🔐 Cargar client_secret.json desde resources/google
        var secrets = GoogleClientSecrets.load(
                JSON_FACTORY,
                new InputStreamReader(
                        GmailTokenGenerator.class.getResourceAsStream(
                                "/google/client_secret_681187238986-1qkrinl011b4trcuhm5fj5sc560g58a6.apps.googleusercontent.com.json"
                        )
                )
        );

        // Carpeta donde se guardará el token
        Path tokensPath = Path.of("src/main/resources/google/tokens");

        var flow = new GoogleAuthorizationCodeFlow.Builder(
                httpTransport,
                JSON_FACTORY,
                secrets,
                List.of("https://www.googleapis.com/auth/gmail.send")
        )
                .setDataStoreFactory(
                        new FileDataStoreFactory(tokensPath.toFile())
                )
                .setAccessType("offline") // ← genera refresh token
                .build();

        var receiver = new LocalServerReceiver.Builder()
                .setPort(8888)
                .build();

        new AuthorizationCodeInstalledApp(flow, receiver)
                .authorize("user");

        System.out.println("Token Gmail generado correctamente");
    }
}
