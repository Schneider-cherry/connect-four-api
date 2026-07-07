package sk.tuke.gamestudio.service;

import org.springframework.web.client.RestTemplate;
import sk.tuke.gamestudio.entity.Rating;

import java.util.Objects;

/** {@link RatingService} implementation that calls the GameStudio REST API. */
public class RatingServiceClient implements RatingService {

    private final RestTemplate restTemplate;
    private final String url;

    public RatingServiceClient(RestTemplate restTemplate, String apiBaseUrl) {
        this.restTemplate = restTemplate;
        this.url = apiBaseUrl + "/api/ratings";
    }

    @Override
    public void setRating(Rating rating) {
        restTemplate.postForEntity(url, rating, Void.class);
    }

    @Override
    public int getAverageRating(String game) {
        return Objects.requireNonNull(
                restTemplate.getForEntity(url + "/average/" + game, Integer.class).getBody());
    }

    @Override
    public int getPlayerRating(String game, String player) {
        return Objects.requireNonNull(
                restTemplate.getForEntity(url + "/" + game + "/" + player, Integer.class).getBody());
    }

    @Override
    public void reset() {
        restTemplate.delete(url);
    }
}
