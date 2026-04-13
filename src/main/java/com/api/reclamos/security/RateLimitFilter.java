package com.api.reclamos.security;

import io.github.bucket4j.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimitFilter extends OncePerRequestFilter {

    private final Map<String, Bucket>  buckets = new ConcurrentHashMap<>();

    // Crear un bucket por IP con límite configurable
    private Bucket createNewBucket() {
        Bandwidth limit = Bandwidth.builder()
                .capacity(300) // 300 requests
                .refillGreedy(300, Duration.ofMinutes(1)) // por minuto
                .build();

        return Bucket.builder()
                .addLimit(limit)
                .build();
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain
    ) throws IOException, ServletException {

        // Permitir solicitudes OPTIONS (CORS preflight)
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            chain.doFilter(request, response);
            return;
        }

        String path = request.getRequestURI();

        // Excluir endpoints públicos
        if (path.startsWith("/api/public/")) {
            chain.doFilter(request, response);
            return;
        }

        // Obtener la IP real
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty()) {
            ip = request.getRemoteAddr();
        } else {
            // Si vienen varias IPs en X-Forwarded-For, tomar la primera
            ip = ip.split(",")[0].trim();
        }

        // Obtener o crear bucket para esa IP
        Bucket bucket = buckets.computeIfAbsent(ip, k -> createNewBucket());

        if (bucket.tryConsume(1)) {
            chain.doFilter(request, response);
        } else {
            response.setStatus(429);
            response.getWriter().write("Too many requests");
        }
    }
}