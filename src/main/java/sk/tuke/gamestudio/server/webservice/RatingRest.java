package sk.tuke.gamestudio.server.webservice;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.service.RatingService;

import java.util.Date;

@RestController
@RequestMapping("/api/ratings")
public class RatingRest {

    private final RatingService ratingService;

    public RatingRest(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    @GetMapping("/average/{game}")
    public int getAverageRating(@PathVariable String game) {
        return ratingService.getAverageRating(game);
    }

    @GetMapping("/{game}/{player}")
    public int getPlayerRating(@PathVariable String game, @PathVariable String player) {
        return ratingService.getPlayerRating(game, player);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void setRating(@Valid @RequestBody Rating rating) {
        if (rating.getPlayedAt() == null) {
            rating.setPlayedAt(new Date());
        }
        ratingService.setRating(rating);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void reset() {
        ratingService.reset();
    }
}
