package com.vending;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class VendingMachineApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(VendingMachineApiApplication.class, args);
    }

}
