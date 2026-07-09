package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.server.GameStudioServer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = {GameStudioServer.class, TestJpaConfiguration.class})
public class RatingServiceJPATest {

    @Autowired
    private RatingService ratingService;

    private final String GAME = "ConnectFour";
    private final String PLAYER = "Tester";

    @BeforeEach
    public void reset() {
        ratingService.reset();
    }

    @Test
    public void testSetAndGetPlayerRating() {
        ratingService.setRating(new Rating(PLAYER, GAME, 4, new Date()));
        int rating = ratingService.getPlayerRating(GAME, PLAYER);
        assertEquals(4, rating);
    }

    @Test
    public void testGetAverageRating() {
        ratingService.setRating(new Rating("Tester1", GAME, 3, new Date()));
        ratingService.setRating(new Rating("Tester2", GAME, 5, new Date()));
        int avg = ratingService.getAverageRating(GAME);
        assertEquals(4, avg); // (3 + 5) / 2 = 4
    }
}
