package com.example.web;

import com.example.web.util.StartUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@Slf4j
@SpringBootApplication
public class WebApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(WebApplication.class, args);
        log.info("接口地址==>http://localhost:9091/doc.html#/home");
    }

    @Override
    public void run(String... args) throws Exception {
             // StartUtils.startNginx("http://127.0.0.1:8080");

    }
}
