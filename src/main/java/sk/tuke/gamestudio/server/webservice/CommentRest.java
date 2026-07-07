package sk.tuke.gamestudio.server.webservice;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.service.CommentService;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentRest {

    private final CommentService commentService;

    public CommentRest(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping("/{game}")
    public List<Comment> getComments(@PathVariable String game) {
        return commentService.getComments(game);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addComment(@Valid @RequestBody Comment comment) {
        if (comment.getCommentedAt() == null) {
            comment.setCommentedAt(new Date());
        }
        commentService.addComment(comment);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void reset() {
        commentService.reset();
    }
}
