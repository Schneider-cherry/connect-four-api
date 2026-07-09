package sk.tuke.gamestudio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.client.RestTemplate;
import sk.tuke.gamestudio.entity.StepCounter;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class StepCounterServiceClient implements StepCounterService {
    private final String url = "http://localhost:8080/api/StepCounter";

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public void addCount(StepCounter stepCounter) {
        restTemplate.postForEntity(url, stepCounter, Void.class);
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("Reset is not supported on web interface");
    }

    @Override
    public List<StepCounter> getBestScores(String game) {
        return Arrays.asList(Objects.requireNonNull(
                restTemplate.getForEntity(url + "/" + game, StepCounter[].class).getBody()));
    }

    //for tests
    public void setRestTemplate(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
}
