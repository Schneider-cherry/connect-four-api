package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Rating;

public interface RatingService {
    void setRating(Rating rating);
    int getAverageRating(String game);
    void reset();
    int getPlayerRating(String game, String player);
}
