package praktikum.config;

import java.time.Duration;

// Таймауты для явных ожиданий
public class Timeouts {

    public static final Duration DEFAULT_WAIT = Duration.ofSeconds(10);

    private Timeouts() {
    }
}