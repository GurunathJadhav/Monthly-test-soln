package com.aseuro.service;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimitService {

    private static final int MAX_REQUESTS_PER_MINUTE = 10;
    private static final long WINDOW_DURATION_MS = 60_000; // 1 minute

    private static class RateLimitInfo {
        int requestCount;
        long windowStartTime;
    }

    private final Map<String, RateLimitInfo> rateLimitCache = new ConcurrentHashMap<>();

    public synchronized boolean isAllowed(String clientIp) {
        long now = Instant.now().toEpochMilli();
        RateLimitInfo info = rateLimitCache.getOrDefault(clientIp, new RateLimitInfo());

        // If window expired → reset
        if (now - info.windowStartTime >= WINDOW_DURATION_MS) {
            info.requestCount = 0;
            info.windowStartTime = now;
        }

        // Increment request count
        info.requestCount++;
        rateLimitCache.put(clientIp, info);

        // Allow if under limit
        return info.requestCount <= MAX_REQUESTS_PER_MINUTE;
    }

    public long getTimeToReset(String clientIp) {
        RateLimitInfo info = rateLimitCache.get(clientIp);
        if (info == null) return 0;
        return (info.windowStartTime + WINDOW_DURATION_MS - Instant.now().toEpochMilli()) / 1000;
    }

    public int getRemainingRequests(String clientIp) {
        RateLimitInfo info = rateLimitCache.get(clientIp);
        if (info == null) return MAX_REQUESTS_PER_MINUTE;
        return Math.max(0, MAX_REQUESTS_PER_MINUTE - info.requestCount);
    }
}
