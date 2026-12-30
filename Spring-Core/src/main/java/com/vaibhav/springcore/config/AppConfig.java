package com.vaibhav.springcore.config;

import com.vaibhav.springcore.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.vaibhav.springcore")
public class AppConfig {

    @Bean("myUser")
    public User getUser(){
        return new User("Vaibhav", 20);
    }
}