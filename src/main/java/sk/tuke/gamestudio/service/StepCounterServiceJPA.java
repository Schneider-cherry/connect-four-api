package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.StepCounter;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

@Transactional
public class StepCounterServiceJPA implements StepCounterService{
        @PersistenceContext
        private EntityManager entityManager;

        @Override
        public void addCount(StepCounter stepCounter) {
            try {
                StepCounter existing = entityManager.createQuery(
                                "SELECT s FROM StepCounter s WHERE s.player = :player AND s.game = :game",
                                StepCounter.class)
                        .setParameter("player", stepCounter.getPlayer())
                        .setParameter("game", stepCounter.getGame())
                        .getSingleResult();

                existing.setGame(stepCounter.getGame());
                existing.setPlayedAt(stepCounter.getPlayedAt());
                existing.setCounter(stepCounter.getCounter());

                entityManager.merge(existing);
            } catch (jakarta.persistence.NoResultException e) {
                entityManager.persist(stepCounter);
            }
        }

        @Override
    public void reset() {
        entityManager.createQuery("DELETE FROM StepCounter").executeUpdate();
    }

    @Override
    public List<StepCounter> getBestScores(String game) {
        return   entityManager.createQuery(
                        "SELECT s FROM StepCounter s WHERE s.game = :game ORDER BY s.counter ASC",
                 StepCounter.class)
                .setParameter("game", game)
                .getResultList();
    }
}