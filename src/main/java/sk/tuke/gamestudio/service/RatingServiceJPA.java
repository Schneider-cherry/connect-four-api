package sk.tuke.gamestudio.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import sk.tuke.gamestudio.entity.Rating;

import java.util.List;

@Transactional
public class RatingServiceJPA implements RatingService {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void setRating(Rating rating) {
        entityManager.createQuery("DELETE FROM Rating r WHERE r.player = :player AND r.game = :game")
                .setParameter("player", rating.getPlayer())
                .setParameter("game", rating.getGame())
                .executeUpdate();

        entityManager.persist(rating);
    }

    @Override
    public int getAverageRating(String game) {
        Double avg = (Double) entityManager.createQuery(
                        "SELECT AVG(r.rating) FROM Rating r WHERE r.game = :game")
                .setParameter("game", game)
                .getSingleResult();
        return avg != null ? avg.intValue() : 0;
    }

    @Override
    public int getPlayerRating(String game, String player) {
        List<Integer> result = entityManager.createQuery(
                        "SELECT r.rating FROM Rating r WHERE r.game = :game AND r.player = :player", Integer.class)
                .setParameter("game", game)
                .setParameter("player", player)
                .setMaxResults(1)
                .getResultList();

        return result.isEmpty() ? 0 : result.get(0);
    }

    @Override
    public void reset() {
        entityManager.createQuery("DELETE FROM Rating").executeUpdate();
    }
}
