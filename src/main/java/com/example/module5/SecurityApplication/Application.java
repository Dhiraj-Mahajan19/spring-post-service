package com.example.module5.SecurityApplication;

import com.example.module5.SecurityApplication.services.DataService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class Application {

    private final DataService dataService;

    @Value("${my.variable}")
    private String myValue;

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
