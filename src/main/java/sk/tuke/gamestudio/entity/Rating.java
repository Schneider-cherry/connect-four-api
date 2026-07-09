package sk.tuke.gamestudio.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.io.Serializable;
import java.util.Date;
@Entity
public class Rating  implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ident;

    private String game;
    private String player;
    private Date played_at;
    private int rating;


    public Rating(String player, String game, int rating, Date playedAt) {
        this.player = player;
        this.game = game;
        this.rating = rating;
        this.played_at = playedAt;
    }

    public Rating() {

    }

    public String getGame() {
        return game;
    }

    public String getPlayer() {
        return player;
    }

    public Date getPlayed_at() {
        return played_at;
    }

    public int getRating() {
        return rating;
    }

    public int getIdent() {
        return ident;
    }
}
