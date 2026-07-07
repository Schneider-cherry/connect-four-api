package sk.tuke.gamestudio.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.io.Serializable;
import java.util.Date;

/**
 * A player's 1-5 star rating of a game.
 */
@Entity
public class Rating implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ident;

    @NotBlank
    @Column(nullable = false)
    private String player;

    @NotBlank
    @Column(nullable = false)
    private String game;

    @Column(name = "played_at", nullable = false)
    private Date playedAt;

    @Min(1)
    @Max(5)
    private int rating;

    public Rating() {
    }

    public Rating(String player, String game, int rating, Date playedAt) {
        this.player = player;
        this.game = game;
        this.rating = rating;
        this.playedAt = playedAt;
    }

    public int getIdent() {
        return ident;
    }

    public String getPlayer() {
        return player;
    }

    public void setPlayer(String player) {
        this.player = player;
    }

    public String getGame() {
        return game;
    }

    public void setGame(String game) {
        this.game = game;
    }

    public Date getPlayedAt() {
        return playedAt;
    }

    public void setPlayedAt(Date playedAt) {
        this.playedAt = playedAt;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
}
