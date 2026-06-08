package com.example.module5.SecurityApplication;

import com.example.module5.SecurityApplication.services.DataService;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@RequiredArgsConstructor
class ApplicationTests implements CommandLineRunner {

    private final DataService dataService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(dataService.getData());
    }
}
