
package fr.mines.smartbin;

import ch.qos.logback.classic.spi.ILoggingEvent;

import org.springframework.boot.json.JsonWriter;
import org.springframework.boot.logging.structured.StructuredLoggingJsonMembersCustomizer;

/**
 * Adds a timestamp and trace ID to every JSON log.
 */
public class LogCustomizer
        implements StructuredLoggingJsonMembersCustomizer<ILoggingEvent> {

    @Override
    public void customize(JsonWriter.Members<ILoggingEvent> members) {
        members.add("timestamp", event ->
                event.getInstant().toString());

        members.add("trace_id", event ->
                event.getMDCPropertyMap()
                        .getOrDefault("request_trace_id", "system"));
    }
}

