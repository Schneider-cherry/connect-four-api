package sk.tuke.gamestudio;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import sk.tuke.gamestudio.game.connectfour.consoleui.ConsoleUI;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.StepCounterService;

/**
 * Starts the console UI when the {@code game} profile is active
 * (used by the {@link SpringClient} console client).
 */
@Configuration
@Profile("game")
public class GameRunnerConfig {

    @Bean
    public CommandLineRunner runner(ConsoleUI console) {
        return args -> console.play();
    }

    @Bean
    public ConsoleUI console(StepCounterService stepCounterService,
                             RatingService ratingService,
                             CommentService commentService) {
        return new ConsoleUI(stepCounterService, ratingService, commentService);
    }
}
