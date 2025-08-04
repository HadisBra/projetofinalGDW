package com.example.demo.Controller;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ConfiguracaoSpringMvc implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("upload");
        registry.addViewController("/cadastra-produto").setViewName("cadastra-produto");
        registry.addViewController("/cadastrar-cliente").setViewName("cadastrar-cliente");
        registry.addViewController("/consulta").setViewName("consulta");
    }
}
