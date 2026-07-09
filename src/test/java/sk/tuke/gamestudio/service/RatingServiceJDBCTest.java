package sk.tuke.gamestudio.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sk.tuke.gamestudio.entity.Rating;


import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class RatingServiceJDBCTest {
    private final RatingService service = new RatingServiceJDBC();

    @BeforeEach
    void resetDb() {
        service.reset();
    }

    @Test
    void testSetAndGetRating() {
        Rating rating = new Rating("testPlayer-Jan", "ConnectFour", 5, new Date());
        service.setRating(rating);

        int retrieved = service.getPlayerRating("ConnectFour", "testPlayer-Jan");
        assertEquals(5, retrieved);
    }

    @Test
    void testAverageRating() {
        service.setRating(new Rating("testPlayer-Jan", "ConnectFour", 3, new Date()));
        service.setRating(new Rating("testPlayer-čipok", "ConnectFour", 5, new Date()));
        int avg = service.getAverageRating("ConnectFour");
        assertTrue(avg >= 3 && avg <= 5);
    }
}
