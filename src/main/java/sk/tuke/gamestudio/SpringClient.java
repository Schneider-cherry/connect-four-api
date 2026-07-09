package sk.tuke.gamestudio;

import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.web.client.RestTemplate;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.CommentServiceClient;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.RatingServiceClient;
import sk.tuke.gamestudio.service.StepCounterService;
import sk.tuke.gamestudio.service.StepCounterServiceClient;

/**
 * Console client entry point: runs the console UI against the REST API of a
 * running GameStudio server instead of talking to the database directly.
 */
@SpringBootApplication
@ComponentScan(excludeFilters = @ComponentScan.Filter(type = FilterType.REGEX,
        pattern = "sk.tuke.gamestudio.server.*"))
public class SpringClient {

    public static void main(String[] args) {
        new SpringApplicationBuilder(SpringClient.class)
                .web(WebApplicationType.NONE)
                .profiles("game")
                .run(args);
    }

    @Bean
    public StepCounterService stepCounterService() {
        return new StepCounterServiceClient();
    }

    @Bean
    public CommentService commentService() {
        return new CommentServiceClient();
    }

    @Bean
    public RatingService ratingService() {
        return new RatingServiceClient();
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
