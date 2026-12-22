
package fr.mines.smartbin;

import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;

import org.springframework.stereotype.Component;

/**
 * Exposes metrics related to smart bin collection.
 */
@Component
public class SmartBinMetrics {

    public SmartBinMetrics(MeterRegistry registry, SmartBinService service) {
        Gauge.builder("smartbin.collection.required", service,
                SmartBinMetrics::countBinsToCollect)
                .description("Number of bins requiring collection")
                .register(registry);
    }

    private static double countBinsToCollect(SmartBinService service) {
        return service.findAll().stream()
                .filter(SmartBin::isNeedsCollection)
                .count();
    }
}
