package com.aseuro.interceptor;

import com.aseuro.service.RateLimitService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;

@Component
public class RateLimitingInterceptor implements HandlerInterceptor {

    private final RateLimitService rateLimitService;

    public RateLimitingInterceptor(RateLimitService rateLimitService) {
        this.rateLimitService = rateLimitService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {

        String uri = request.getRequestURI();
        if (uri.startsWith("/actuator/health") || uri.startsWith("/api/health")) {
            return true;
        }

        String clientIp = getClientIp(request);
        boolean allowed = rateLimitService.isAllowed(clientIp);

        long resetIn = rateLimitService.getTimeToReset(clientIp);
        int remaining = rateLimitService.getRemainingRequests(clientIp);

        // Set headers
        response.setHeader("X-RateLimit-Remaining", String.valueOf(remaining));
        response.setHeader("X-RateLimit-Reset", String.valueOf(resetIn));

        if (!allowed) {
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            response.getWriter().write("Rate limit exceeded. Try again in " + resetIn + " seconds.");
            return false;
        }

        return true;
    }

    private String getClientIp(HttpServletRequest request) {
        String forwarded = request.getHeader("X-Forwarded-For");
        if (forwarded != null && !forwarded.isEmpty()) {
            return forwarded.split(",")[0];
        }
        return request.getRemoteAddr();
    }
}
