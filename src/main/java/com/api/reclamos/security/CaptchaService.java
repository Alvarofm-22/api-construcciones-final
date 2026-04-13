package com.api.reclamos.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class CaptchaService {

    @Value("${captcha.secret}")
    private String secret;

    private final RestTemplate rest = new RestTemplate();

    public boolean validar(String token) {
        String url =
                "https://www.google.com/recaptcha/api/siteverify" +
                        "?secret=" + secret +
                        "&response=" + token;

        Map res = rest.postForObject(url, null, Map.class);
        return Boolean.TRUE.equals(res.get("success"));
    }
}
