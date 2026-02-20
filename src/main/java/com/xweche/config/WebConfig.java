package com.xweche.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${upload.images-dir:uploads/images}")
    private String imagesDir;

    @Value("${upload.videos-dir:uploads/videos}")
    private String videosDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String imagesPath = Paths.get(imagesDir).toAbsolutePath().toUri().toString();
        String videosPath = Paths.get(videosDir).toAbsolutePath().toUri().toString();

        registry.addResourceHandler("/api/uploads/images/**")
                .addResourceLocations(imagesPath);

        registry.addResourceHandler("/api/uploads/videos/**")
                .addResourceLocations(videosPath);
    }
}
