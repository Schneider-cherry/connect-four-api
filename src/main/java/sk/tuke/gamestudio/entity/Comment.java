package sk.tuke.gamestudio.entity;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;

@Entity
public class Comment  implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ident;

    @Column(nullable = false)
    private String player;
    private String game;
    private String comment;

    private Date commented_at;
    private int rating;


    public Comment(String player, String game, String comment, Date commented_at, int rating) {
        this.player = player;
        this.game = game;
        this.comment = comment;
        this.commented_at = commented_at;
        this.rating = rating;
    }

    public Comment() {
    }

    public String getComment() {
        return comment;
    }

    public Date getCommented_at() {
        return commented_at;
    }

    public String getGame() {
        return game;
    }

    public void setGame(String game) {this.game = game;}

    public String getPlayer() {return player;}
    public int getIdent() {
        return ident;
    }
    public int getRating() {
        return rating;
    }

}