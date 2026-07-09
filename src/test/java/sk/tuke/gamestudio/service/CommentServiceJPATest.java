package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.server.GameStudioServer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = {GameStudioServer.class, TestJpaConfiguration.class})
public class CommentServiceJPATest {

    @Autowired
    private CommentService commentService;

    private static final String GAME = "ConnectFour";

    @BeforeEach
    public void reset() {
        commentService.reset();
    }

    @Test
    public void testAddAndGetComments() {
        Comment comment = new Comment("Tester", GAME, "Test comment", new Date(), 4);
        commentService.addComment(comment);

        List<Comment> comments = commentService.getComments(GAME);
        assertFalse(comments.isEmpty());
        assertEquals("Tester", comments.get(0).getPlayer());
    }
}