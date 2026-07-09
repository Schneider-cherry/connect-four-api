package sk.tuke.gamestudio.server;

import jakarta.persistence.Entity;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


import sk.tuke.gamestudio.service.*;

@SpringBootApplication
@Configuration
@EntityScan (basePackages = "sk.tuke.gamestudio.entity")
public class GameStudioServer {
    public static void main(String[] args){
        SpringApplication.run(GameStudioServer.class);
    }

    @Bean
    public StepCounterService stepCounterService(){
        return new StepCounterServiceJPA();
    }
    @Bean
    public CommentService commentService(){
        return new CommentServiceJPA();
    }
    @Bean
    public RatingService ratingService() {
        return new RatingServiceJPA();
    }
}

