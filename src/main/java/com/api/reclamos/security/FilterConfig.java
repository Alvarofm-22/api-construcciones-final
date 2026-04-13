package com.api.reclamos.security;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

@Configuration
public class FilterConfig {

    private final RateLimitFilter rateLimitFilter;

    public FilterConfig(RateLimitFilter rateLimitFilter) {
        this.rateLimitFilter = rateLimitFilter;
    }

    @Bean
    public FilterRegistrationBean<RateLimitFilter> rateLimit() {

        FilterRegistrationBean<RateLimitFilter> reg =
                new FilterRegistrationBean<>();

        reg.setFilter(rateLimitFilter);
        reg.addUrlPatterns("/api/public/*");
        reg.setOrder(Ordered.LOWEST_PRECEDENCE);

        return reg;
    }
}
