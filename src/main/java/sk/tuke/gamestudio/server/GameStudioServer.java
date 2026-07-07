package sk.tuke.gamestudio.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.CommentServiceJPA;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.RatingServiceJPA;
import sk.tuke.gamestudio.service.StepCounterService;
import sk.tuke.gamestudio.service.StepCounterServiceJPA;

/**
 * Web server entry point: serves the Thymeleaf/htmx UI and the REST API,
 * backed by the JPA service implementations. Component scanning is limited
 * to the {@code server} package on purpose - the console client
 * ({@link sk.tuke.gamestudio.SpringClient}) lives in the parent package and
 * must not be picked up here.
 */
@SpringBootApplication
@EntityScan(basePackages = "sk.tuke.gamestudio.entity")
public class GameStudioServer {

    public static void main(String[] args) {
        SpringApplication.run(GameStudioServer.class, args);
    }

    @Bean
    public StepCounterService stepCounterService() {
        return new StepCounterServiceJPA();
    }

    @Bean
    public CommentService commentService() {
        return new CommentServiceJPA();
    }

    @Bean
    public RatingService ratingService() {
        return new RatingServiceJPA();
    }
}
