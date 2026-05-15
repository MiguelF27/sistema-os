package com.arquiteturasoftware.sistema_os.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Libera todas as rotas da sua API (ex: /api/auth, /api/ordens)
                .allowedOriginPatterns("*") // Libera qualquer front-end de acessar (ideal para desenvolvimento)
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS") // Libera os verbos HTTP
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}