package com.example.web.config;

import com.example.web.constant.Constants;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                // .allowedOrigins("*")
                .allowedOriginPatterns("*")
                .allowedHeaders("*")
                .allowedMethods("*")
                .allowCredentials(true);
    }


    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/files/**").addResourceLocations("file:" + Constants.PROJECT_ROOT_DIRECTORY);
//        registry.addResourceHandler("/static/**").addResourceLocations("classpath:/static/");
//        registry.addResourceHandler("/uploads/img/**").addResourceLocations("classpath:/uploads/img/");
//        registry.addResourceHandler("/assets/**").addResourceLocations("classpath:/assets/");
//        registry.addResourceHandler("/guns-devops/**").addResourceLocations("classpath:/guns-devops/");
//
//        // 流程设计器
        registry.addResourceHandler("/designer/**").addResourceLocations("classpath:/designer/");

        //静态资源

        registry.addResourceHandler("/assets/**").addResourceLocations("classpath:/static/assets/").resourceChain(true);
        registry.addResourceHandler("/json/**").addResourceLocations("classpath:/static/json/").resourceChain(true);
        registry.addResourceHandler("/tinymce/**").addResourceLocations("classpath:/tinymce/assets/").resourceChain(true);
        registry.addResourceHandler("/favicon.ico").addResourceLocations("classpath:/favicon.ico").resourceChain(true);
        registry.addResourceHandler("/img.png").addResourceLocations("classpath:/static/img.png").resourceChain(true);
        WebMvcConfigurer.super.addResourceHandlers(registry);
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("forward:/index.html");
        WebMvcConfigurer.super.addViewControllers(registry);
    }


}
