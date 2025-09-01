package com.example.core.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

@Service
public class HelloService {
    @PostConstruct
    void init(){
        System.out.println("HelloService init");
    }

    public String hello(){
        return "hello";
    }

    @PreDestroy
    void destroy(){
        System.out.println("Bye from HelloService");
    }
}
