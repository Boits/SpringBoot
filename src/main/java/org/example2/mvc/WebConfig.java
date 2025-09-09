package org.example2.mvc;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
//@EnableWebMvc - не используется для Spring Boot (т.к. есть автоматически)
public class WebConfig implements WebMvcConfigurer {

    // для обработки представлений, таких как JSP
//    @Bean
//    public InternalResourceViewResolver viewResolver() {
//        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
//        resolver.setPrefix("/WEB-INF/views/");
//        resolver.setSuffix(".jsp");
//        return resolver;
//    }
/*
or настройка в application.yml

spring.mvc.view.prefix=/WEB-INF/views/
spring.mvc.view.suffix=.jsp
 */

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new MyInterceptor())
                .addPathPatterns("/api/search");
    }
}