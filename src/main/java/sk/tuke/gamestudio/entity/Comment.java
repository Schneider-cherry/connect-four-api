package sk.tuke.gamestudio.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.io.Serializable;
import java.util.Date;

/**
 * A player's comment on a game, optionally carrying the rating the player
 * had given at the time of commenting.
 */
@Entity
public class Comment implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ident;

    @NotBlank
    @Column(nullable = false)
    private String player;

    @NotBlank
    @Column(nullable = false)
    private String game;

    @NotBlank
    @Size(max = 1000)
    @Column(nullable = false, length = 1000)
    private String comment;

    @Column(name = "commented_at", nullable = false)
    private Date commentedAt;

    @Min(0)
    @Max(5)
    private int rating;

    public Comment() {
    }

    public Comment(String player, String game, String comment, Date commentedAt, int rating) {
        this.player = player;
        this.game = game;
        this.comment = comment;
        this.commentedAt = commentedAt;
        this.rating = rating;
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

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Date getCommentedAt() {
        return commentedAt;
    }

    public void setCommentedAt(Date commentedAt) {
        this.commentedAt = commentedAt;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
}
