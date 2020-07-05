package com.itsMicah.app;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;

@Configuration
public class StaticResourceConfiguration extends WebMvcConfigurerAdapter {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String fileStorageLocation = System.getenv("PORTFOLIO_UPLOAD_FOLDER");
        String resourceLocation = String.format("file:%s", fileStorageLocation);
        registry.addResourceHandler("/public/**").addResourceLocations(resourceLocation);
    }
}