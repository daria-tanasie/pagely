package ro.pagely.books;

import jakarta.servlet.http.*;
import java.util.concurrent.ThreadLocalRandom;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class FaultInjection implements WebMvcConfigurer, HandlerInterceptor {
    private final double errorRate;
    private final long latencyMs;

    FaultInjection(@Value("${FAULT_ERROR_RATE:0}") double errorRate,
                   @Value("${FAULT_LATENCY_MS:0}") long latencyMs) {
        this.errorRate = errorRate;
        this.latencyMs = latencyMs;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(this).addPathPatterns("/api/**");
    }

    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler)
            throws Exception {
        if (latencyMs > 0) Thread.sleep(latencyMs);
        if (ThreadLocalRandom.current().nextDouble() < errorRate) {
            res.sendError(500, "injected fault");
            return false;
        }
        return true;
    }
}