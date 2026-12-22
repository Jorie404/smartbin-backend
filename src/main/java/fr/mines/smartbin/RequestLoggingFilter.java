
package fr.mines.smartbin;

import java.io.IOException;
import java.util.UUID;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Adds a trace ID to each HTTP request.
 */
@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger log =
            LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String traceId = UUID.randomUUID().toString();
        MDC.put("request_trace_id", traceId);
        response.setHeader("X-Trace-Id", traceId);

        try {
            log.info("Request received: {}",
                    request.getMethod());

            filterChain.doFilter(request, response);

            log.info("Request completed with status {}",
                    response.getStatus());
        } catch (ServletException | IOException | RuntimeException e) {
            log.error("Request failed");
            throw e;
        } finally {
            MDC.remove("request_trace_id");
        }
    }
}
