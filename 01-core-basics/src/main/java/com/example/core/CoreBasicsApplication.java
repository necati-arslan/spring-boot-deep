package com.example.core;

import com.example.core.service.HelloService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CoreBasicsApplication {
    public static void main(String[] args) {

        ConfigurableApplicationContext ctx =
                SpringApplication.run(CoreBasicsApplication.class, args);

        HelloService helloService = ctx.getBean(HelloService.class);
        System.out.println(helloService.hello());
        System.out.println(ctx.getBeansOfType(Object.class));

    }
}
