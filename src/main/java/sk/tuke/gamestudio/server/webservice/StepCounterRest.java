package sk.tuke.gamestudio.server.webservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sk.tuke.gamestudio.entity.StepCounter;
import sk.tuke.gamestudio.service.StepCounterService;

import java.util.List;


@RestController
@RequestMapping("/api/StepCounter")
public class StepCounterRest {

    @Autowired
    private StepCounterService stepCounterService;

    @GetMapping("/{game}")
    public List<StepCounter> getBestScores(@PathVariable String game){
        return stepCounterService.getBestScores(game);
    }

    @PostMapping
    public void addStepCounter(@RequestBody StepCounter stepCounter){
        stepCounterService.addCount(stepCounter);
    }

}
