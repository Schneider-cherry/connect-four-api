package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.StepCounter;

import java.util.List;

public interface StepCounterService {
    void addCount(StepCounter stepCounter);
    void reset();
    List<StepCounter> getBestScores(String game);
}
