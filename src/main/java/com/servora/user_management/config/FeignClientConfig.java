package com.servora.user_management.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import io.micrometer.common.util.StringUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Configuration
public class FeignClientConfig {

    @Bean
    public RequestInterceptor requestInterceptor() {
        return (RequestTemplate template) -> {

            ServletRequestAttributes attributes =
                    (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

            if (attributes != null) {
                HttpServletRequest request = attributes.getRequest();

                String authorization =
                        request.getHeader("Authorization");
                String apiKey = request.getHeader("X-API-Key");

                if (StringUtils.isNotBlank(authorization)) {
                    template.header("Authorization", authorization);
                }
                if(StringUtils.isNotBlank(apiKey)){
                    template.header("X-API-Key",apiKey);
                }
            }
        };
    }
}