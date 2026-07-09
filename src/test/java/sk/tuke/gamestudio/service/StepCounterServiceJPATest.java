package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.StepCounter;
import sk.tuke.gamestudio.server.GameStudioServer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = {GameStudioServer.class, TestJpaConfiguration.class})
public class StepCounterServiceJPATest {

    @Autowired
    private StepCounterService stepCounterService;

    private final String GAME = "ConnectFour";

    @BeforeEach
    public void reset() {
        stepCounterService.reset();
    }

    @Test
    public void testAddAndGetBestScores() {
        StepCounter counter = new StepCounter("TesterPlayer", GAME, 7, new Date());
        stepCounterService.addCount(counter);

        List<StepCounter> scores = stepCounterService.getBestScores(GAME);
        assertFalse(scores.isEmpty());
        assertEquals("TesterPlayer", scores.get(0).getPlayer());
        assertEquals(7, scores.get(0).getCounter());
    }
}
