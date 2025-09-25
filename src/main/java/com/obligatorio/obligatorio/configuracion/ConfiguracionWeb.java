package com.obligatorio.obligatorio.configuracion;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ConfiguracionWeb implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/subidos/**").addResourceLocations("file:C:/ArchivosSubidos");
        WebMvcConfigurer.super.addResourceHandlers(registry);
    }
}
