package com.vividone.orders;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OrdersApplication implements CommandLineRunner {

    @Value("${spring.profiles.active:default}")
    private String activeProfile;

    @Value("${server.port:8080}")
    private String serverPort;

    @Value("${app.version:1.2.0}")
    private String appVersion;

    public static void main(String[] args) {
        SpringApplication.run(OrdersApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("[SPRING-BOOT] orders-springboot-service v" + appVersion
            + " | PROFILE=" + activeProfile + " | PORT=" + serverPort);
        if (Boolean.parseBoolean(System.getenv().getOrDefault("SMOKE_TEST", "false"))) {
            System.exit(0);
        }
    }
}
