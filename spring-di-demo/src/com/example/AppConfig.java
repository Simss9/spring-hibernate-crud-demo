package com.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Course courseBean() {
        return new Course("Spring Framework");
    }

    @Bean
    public Student studentBean() {
        return new Student(courseBean());
    }
}


