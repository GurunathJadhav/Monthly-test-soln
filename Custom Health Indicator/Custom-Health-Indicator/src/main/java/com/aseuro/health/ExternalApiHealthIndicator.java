package com.aseuro.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicLong;

@Component("externalApiHealthIndicator") // 👈 important!
public class ExternalApiHealthIndicator implements HealthIndicator {

    private static final String EXTERNAL_API_URL = "https://api.github.com";
    private static final long CACHE_DURATION_MS = 30_000;

    private volatile Health lastHealth = Health.unknown().build();
    private final AtomicLong lastCheckedTime = new AtomicLong(0);
    private volatile Instant lastSuccess = null;

    @Override
    public Health health() {
        long now = System.currentTimeMillis();

        // Use cache if recent
        if (now - lastCheckedTime.get() < CACHE_DURATION_MS) {
            return lastHealth;
        }

        long start = System.currentTimeMillis();
        try {
            URL url = new URL(EXTERNAL_API_URL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setConnectTimeout(3000);
            conn.setReadTimeout(3000);
            conn.setRequestMethod("GET");
            int responseCode = conn.getResponseCode();

            long duration = System.currentTimeMillis() - start;
            if (responseCode == 200) {
                lastSuccess = Instant.now();
                lastHealth = Health.up()
                        .withDetail("externalApi", EXTERNAL_API_URL)
                        .withDetail("responseTimeMs", duration)
                        .withDetail("lastSuccessfulCheck", lastSuccess.toString())
                        .build();
            } else {
                lastHealth = Health.down()
                        .withDetail("externalApi", EXTERNAL_API_URL)
                        .withDetail("responseCode", responseCode)
                        .build();
            }
        } catch (Exception e) {
            long duration = System.currentTimeMillis() - start;
            lastHealth = Health.down(e)
                    .withDetail("externalApi", EXTERNAL_API_URL)
                    .withDetail("responseTimeMs", duration)
                    .withDetail("lastSuccessfulCheck",
                            lastSuccess != null ? lastSuccess.toString() : "never")
                    .build();
        }

        lastCheckedTime.set(now);
        return lastHealth;
    }
}
