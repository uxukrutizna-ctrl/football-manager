package com.example.footballmanager.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${file.upload-dir:#{systemProperties['user.home'] + '/football-manager/uploads'}}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Serve uploaded files under /uploads/** from the external upload directory
        Path uploadsPath = Path.of(uploadDir).toAbsolutePath();
        String location = "file:" + uploadsPath.toString() + "/";
        registry.addResourceHandler("/uploads/**").addResourceLocations(location);
    }
}

