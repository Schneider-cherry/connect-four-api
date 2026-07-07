package sk.tuke.gamestudio.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.io.Serializable;
import java.util.Date;

/**
 * A finished game's score: how many moves the player needed to win.
 */
@Entity
public class StepCounter implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ident;

    @NotBlank
    @Column(nullable = false)
    private String player;

    @NotBlank
    @Column(nullable = false)
    private String game;

    @Min(1)
    private int counter;

    @Column(name = "played_at", nullable = false)
    private Date playedAt;

    public StepCounter() {
    }

    public StepCounter(String player, String game, int counter, Date playedAt) {
        this.player = player;
        this.game = game;
        this.counter = counter;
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

    public int getCounter() {
        return counter;
    }

    public void setCounter(int counter) {
        this.counter = counter;
    }

    public Date getPlayedAt() {
        return playedAt;
    }

    public void setPlayedAt(Date playedAt) {
        this.playedAt = playedAt;
    }
}
