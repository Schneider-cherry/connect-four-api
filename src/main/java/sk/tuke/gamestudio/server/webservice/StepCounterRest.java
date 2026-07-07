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
import sk.tuke.gamestudio.entity.StepCounter;
import sk.tuke.gamestudio.service.StepCounterService;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/scores")
public class StepCounterRest {

    private final StepCounterService stepCounterService;

    public StepCounterRest(StepCounterService stepCounterService) {
        this.stepCounterService = stepCounterService;
    }

    @GetMapping("/{game}")
    public List<StepCounter> getBestScores(@PathVariable String game) {
        return stepCounterService.getBestScores(game);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addScore(@Valid @RequestBody StepCounter stepCounter) {
        if (stepCounter.getPlayedAt() == null) {
            stepCounter.setPlayedAt(new Date());
        }
        stepCounterService.addCount(stepCounter);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void reset() {
        stepCounterService.reset();
    }
}
