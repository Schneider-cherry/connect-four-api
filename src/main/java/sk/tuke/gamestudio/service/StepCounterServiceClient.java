package sk.tuke.gamestudio.service;

import org.springframework.web.client.RestTemplate;
import sk.tuke.gamestudio.entity.StepCounter;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** {@link StepCounterService} implementation that calls the GameStudio REST API. */
public class StepCounterServiceClient implements StepCounterService {

    private final RestTemplate restTemplate;
    private final String url;

    public StepCounterServiceClient(RestTemplate restTemplate, String apiBaseUrl) {
        this.restTemplate = restTemplate;
        this.url = apiBaseUrl + "/api/scores";
    }

    @Override
    public void addCount(StepCounter stepCounter) {
        restTemplate.postForEntity(url, stepCounter, Void.class);
    }

    @Override
    public List<StepCounter> getBestScores(String game) {
        return Arrays.asList(Objects.requireNonNull(
                restTemplate.getForEntity(url + "/" + game, StepCounter[].class).getBody()));
    }

    @Override
    public void reset() {
        restTemplate.delete(url);
    }
}
