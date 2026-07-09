package sk.tuke.gamestudio.entity;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;

@Entity
public class StepCounter implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ident;

    private int counter;
    private String game, player;
    @Temporal(TemporalType.TIMESTAMP)
    private Date playedAt;

    public StepCounter(){

    }


    public StepCounter( String player, String game, int counter ,Date playedAt) {
        this.counter = counter;
        this.game = game;
        this.playedAt = playedAt;
        this.player = player;
    }

    public int getCounter() {
        return counter;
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

    public int getIdent() {
        return ident;
    }
    public String getPlayer() {
        return player;
    }

    public void setPlayedAt(Date playedAt) {
        this.playedAt = playedAt;
    }

    public void setCounter(int counter) {
        this.counter = counter;
    }
}

