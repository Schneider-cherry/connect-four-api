package sk.tuke.gamestudio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.client.RestTemplate;
import sk.tuke.gamestudio.entity.Rating;

import java.util.Objects;

public class RatingServiceClient implements RatingService {
    private final String url = "http://localhost:8080/api/Rating";

    @Autowired
    private RestTemplate restTemplate;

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
        throw new UnsupportedOperationException("Reset is not supported on web interface");
    }
}
