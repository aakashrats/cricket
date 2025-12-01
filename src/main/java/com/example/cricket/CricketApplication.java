package com.example.cricket;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class CricketApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context =  SpringApplication.run(CricketApplication.class, args);



        PlayerService service = context.getBean(PlayerService.class);

        service.displayPlayerInfo();

        context.close();
    }
}
