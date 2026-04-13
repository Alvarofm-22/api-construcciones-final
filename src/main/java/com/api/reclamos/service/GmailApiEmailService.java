package com.api.reclamos.service;

import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.model.Message;

import jakarta.activation.DataHandler;
import jakarta.mail.Message.RecipientType;
import jakarta.mail.Session;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;

import jakarta.activation.DataHandler;
import jakarta.mail.util.ByteArrayDataSource;


import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.Base64;
import java.util.Properties;


@Slf4j
@Service
@ConditionalOnProperty(name = "email.provider", havingValue = "gmail")
public class GmailApiEmailService implements EmailService {

    private final GmailApiClient gmailClient;

    public GmailApiEmailService(GmailApiClient gmailClient) {
        this.gmailClient = gmailClient;
    }

    @Override
    @Async("taskExecutor")
    public void enviarSimple(String to, String subject, String text) {
        enviarCorreo(to, subject, text, null);
    }

    @Override
    @Async("taskExecutor")
    public void enviarConAdjunto(
            String to,
            String subject,
            String text,
            byte[] pdf
    ) {
        enviarCorreo(to, subject, text, pdf);
    }

    private void enviarCorreo(
            String to,
            String subject,
            String text,
            byte[] pdf
    ) {

        try {
            Gmail gmail = gmailClient.getGmailService();

            MimeMessage message =
                    crearMensaje(to, subject, text, pdf);

            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            message.writeTo(buffer);

            Message gmailMessage = new Message();
            gmailMessage.setRaw(
                    Base64.getUrlEncoder()
                            .encodeToString(buffer.toByteArray())
            );

            gmail.users().messages().send("me", gmailMessage).execute();

            log.info("Correo enviado por Gmail API a {}", to);

        } catch (Exception e) {
            log.error("Error enviando correo Gmail API", e);
        }
    }

    private MimeMessage crearMensaje(
            String to,
            String subject,
            String text,
            byte[] pdf
    ) throws Exception {

        Properties props = new Properties();
        Session session = Session.getDefaultInstance(props);

        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress("me"));
        message.setRecipients(
                RecipientType.TO,
                InternetAddress.parse(to)
        );
        message.setSubject(subject, "UTF-8");

        MimeMultipart multipart = new MimeMultipart();

        // ===== CUERPO =====
        MimeBodyPart body = new MimeBodyPart();
        body.setContent(
                "<pre>" + text + "</pre>",
                "text/html; charset=UTF-8"
        );
        multipart.addBodyPart(body);

        // ===== ADJUNTO PDF =====
        if (pdf != null) {
            MimeBodyPart attachment = new MimeBodyPart();
            attachment.setFileName("Constancia_Reclamo.pdf");
            attachment.setDataHandler(
                    new DataHandler(
                            new ByteArrayDataSource(
                                    pdf,
                                    "application/pdf"
                            )
                    )
            );
            multipart.addBodyPart(attachment);
        }

        message.setContent(multipart);
        return message;
    }
}
