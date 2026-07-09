package sk.tuke.gamestudio.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sk.tuke.gamestudio.entity.StepCounter;


import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StepCounterServiceJDBCTest {
    private final StepCounterService service = new StepCounterServiceJDBC();

    @BeforeEach
    void resetDb() {
        service.reset();
    }

    @Test
    void testAddAndGetBestScore() {
        StepCounter s1 = new StepCounter("Tester-JanGenči", "ConnectFour", 7, new Date());
        StepCounter s2 = new StepCounter("Tester-JanGenči", "ConnectFour", 5, new Date());

        service.addCount(s1);
        service.addCount(s2);

        List<StepCounter> best = service.getBestScores("ConnectFour");
        assertFalse(best.isEmpty());

        StepCounter top = best.stream()
                .filter(s -> s.getPlayer().equals("Tester-JanGenči"))
                .findFirst()
                .orElse(null);

        assertNotNull(top);
        assertEquals(5, top.getCounter());
    }
}
