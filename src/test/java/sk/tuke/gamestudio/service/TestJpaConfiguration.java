package sk.tuke.gamestudio.service;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.entity.StepCounter;

@Configuration
@EntityScan(basePackageClasses = {Comment.class, Rating.class, StepCounter.class})
public class TestJpaConfiguration {
}
