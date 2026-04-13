package com.api.reclamos.service;

public interface EmailService {
    void enviarSimple(String to, String subject, String text);
    void enviarConAdjunto(String to, String subject, String text, byte[] pdf);
}
