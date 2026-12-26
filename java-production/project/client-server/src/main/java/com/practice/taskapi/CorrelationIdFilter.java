package com.practice.taskapi;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

/**
 * Tags every log line emitted while handling a request with the same
 * correlation id, via SLF4J's MDC (Mapped Diagnostic Context) -- a
 * thread-local map that {@code application.yml}'s
 * {@code logging.pattern.console} reads through {@code %X{correlationId}}.
 * Reuses an incoming {@code X-Correlation-Id} header if the caller already
 * has one (so an id survives a chain of services calling each other),
 * generates a fresh UUID otherwise, and echoes it back on the response so
 * the caller can correlate their own logs against ours too.
 *
 * <p>MDC is thread-local, and a servlet container reuses threads across
 * requests from a pool -- without removing the key in a {@code finally}
 * block, a later request handled on the same thread would inherit a stale
 * id from this one.
 */
@Component
public class CorrelationIdFilter extends OncePerRequestFilter {
    private static final String HEADER = "X-Correlation-Id";
    private static final String MDC_KEY = "correlationId";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        String correlationId = request.getHeader(HEADER);
        if (correlationId == null || correlationId.isBlank()) {
            correlationId = UUID.randomUUID().toString();
        }
        MDC.put(MDC_KEY, correlationId);
        response.setHeader(HEADER, correlationId);
        try {
            chain.doFilter(request, response);
        } finally {
            MDC.remove(MDC_KEY);
        }
    }
}
