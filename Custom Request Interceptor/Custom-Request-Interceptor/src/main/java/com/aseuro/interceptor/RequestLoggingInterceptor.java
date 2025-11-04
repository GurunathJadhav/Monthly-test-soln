package com.aseuro.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Enumeration;
import java.util.UUID;

@Component
public class RequestLoggingInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingInterceptor.class);
    private static final String CORRELATION_ID_HEADER = "X-Correlation-Id";
    private static final String START_TIME = "startTime";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // Extract or generate Correlation ID
        String correlationId = request.getHeader(CORRELATION_ID_HEADER);
        if (correlationId == null || correlationId.isEmpty()) {
            correlationId = UUID.randomUUID().toString();
            logger.info("Generated new Correlation ID: {}", correlationId);
        }

        // Add to MDC
        MDC.put(CORRELATION_ID_HEADER, correlationId);

        // Log request details
        logger.info("Incoming Request: [{}] {} | Correlation ID: {}", request.getMethod(), request.getRequestURI(), correlationId);
        logger.debug("Headers:");
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String header = headerNames.nextElement();
            logger.debug("{}: {}", header, request.getHeader(header));
        }

        // Store start time for timing
        request.setAttribute(START_TIME, System.currentTimeMillis());

        // Add correlation ID to response header
        response.setHeader(CORRELATION_ID_HEADER, correlationId);

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        long startTime = (long) request.getAttribute(START_TIME);
        long duration = System.currentTimeMillis() - startTime;
        logger.info("Completed Request: [{}] {} | Duration: {} ms | Correlation ID: {}", 
                request.getMethod(), request.getRequestURI(), duration, MDC.get(CORRELATION_ID_HEADER));

        if (ex != null) {
            logger.error("Request ended with exception: {}", ex.getMessage(), ex);
        }

        // Clear MDC to prevent thread pollution
        MDC.clear();
    }
}
