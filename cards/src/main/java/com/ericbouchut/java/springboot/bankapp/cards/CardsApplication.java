package com.ericbouchut.java.springboot.bankapp.cards;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ComponentScans;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
// What do the below annotations bring to the table?
//@ComponentScans( { @ComponentScan("com.ericbouchut.java.springboot.bankapp.cards.controller") } )
//@EnableJpaRepositories("com.ericbouchut.java.springboot.bankapp.cards.repository")
//@EntityScan("com.ericbouchut.java.springboot.bankapp.cards.model")
public class CardsApplication {
    public static void main(String[] args) {
        SpringApplication.run(CardsApplication.class, args);
    }
}