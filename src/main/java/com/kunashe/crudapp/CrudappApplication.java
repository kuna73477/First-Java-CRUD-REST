package com.kunashe.crudapp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CrudappApplication {

    private static final Logger log = LoggerFactory.getLogger(CrudappApplication.class);

    static void main(String[] args) {
        SpringApplication.run(CrudappApplication.class, args);
    }

    @Bean
    public CommandLineRunner loadData(CustomerRepository repository) {
        return args -> {
            repository.save(new Customer("Kunashe", "Mutabeni", "kunashe.mutabeni@example.com"));
            repository.save(new Customer("Tiffany", "Paula", "tiffany.paula@example.com"));
            repository.save(new Customer("Shelton", "Moyo", "shelton.moyo@example.com"));

            log.info("Customers found with findAll():");
            for (Customer c : repository.findAll()) {
                log.info(c.toString());
            }
        };
    }
}