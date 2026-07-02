package com.example.lab2.Config;
import com.example.lab2.repositories.CommentRepository;
import com.example.lab2.repositories.DBCommentRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
@Configuration
@ComponentScan(basePackages = {"com.example.lab2.lifecycle.prototype","com.example.lab2.lifecycle.managed","com.example.lab2.lifecycle.singleton"}) public class AppConfig {
    @Bean
    public CommentRepository commentRepository() {
        return new DBCommentRepository();   // khai bao tuong minh
    }
}

