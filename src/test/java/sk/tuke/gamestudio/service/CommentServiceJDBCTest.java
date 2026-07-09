package sk.tuke.gamestudio.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.CommentServiceJDBC;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CommentServiceJDBCTest {
    private final CommentService service = new CommentServiceJDBC();

    @BeforeEach
    void resetDb() {
        service.reset();
    }

    @Test
    void testAddAndGetComments() {
        Comment comment = new Comment("testPlayer-Jan", "ConnectFour", "Nice game! For my pc..", new Date(), 4);
        service.addComment(comment);

        List<Comment> comments = service.getComments("ConnectFour");
        assertFalse(comments.isEmpty());
        Comment c = comments.get(0);

        assertEquals("testPlayer-Jan", c.getPlayer());
        assertEquals("ConnectFour", c.getGame());
        assertEquals("Nice game! For my pc..", c.getComment());
        assertEquals(4, c.getRating());
        assertNotNull(c.getCommented_at());
    }
}
