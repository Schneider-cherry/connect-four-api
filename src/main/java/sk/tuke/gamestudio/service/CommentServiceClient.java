package sk.tuke.gamestudio.service;

import org.springframework.web.client.RestTemplate;
import sk.tuke.gamestudio.entity.Comment;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** {@link CommentService} implementation that calls the GameStudio REST API. */
public class CommentServiceClient implements CommentService {

    private final RestTemplate restTemplate;
    private final String url;

    public CommentServiceClient(RestTemplate restTemplate, String apiBaseUrl) {
        this.restTemplate = restTemplate;
        this.url = apiBaseUrl + "/api/comments";
    }

    @Override
    public void addComment(Comment comment) {
        restTemplate.postForEntity(url, comment, Void.class);
    }

    @Override
    public List<Comment> getComments(String game) {
        return Arrays.asList(Objects.requireNonNull(
                restTemplate.getForEntity(url + "/" + game, Comment[].class).getBody()));
    }

    @Override
    public void reset() {
        restTemplate.delete(url);
    }
}
