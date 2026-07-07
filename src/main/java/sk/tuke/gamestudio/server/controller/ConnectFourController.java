package sk.tuke.gamestudio.server.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.entity.StepCounter;
import sk.tuke.gamestudio.game.connectfour.core.Field;
import sk.tuke.gamestudio.game.connectfour.core.FieldState;
import sk.tuke.gamestudio.server.session.ConnectFourGame;
import sk.tuke.gamestudio.server.session.UserSession;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.StepCounterService;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Web UI controller for the Connect Four game. Game rules live in the
 * session-scoped {@link ConnectFourGame}; this class only maps requests,
 * invokes services, and prepares the view model.
 */
@Controller
@RequestMapping("/connect-four")
public class ConnectFourController {

    static final String GAME_NAME = "connect-four";

    private final ConnectFourGame game;
    private final UserSession userSession;
    private final CommentService commentService;
    private final RatingService ratingService;
    private final StepCounterService stepCounterService;

    public ConnectFourController(ConnectFourGame game,
                                 UserSession userSession,
                                 CommentService commentService,
                                 RatingService ratingService,
                                 StepCounterService stepCounterService) {
        this.game = game;
        this.userSession = userSession;
        this.commentService = commentService;
        this.ratingService = ratingService;
        this.stepCounterService = stepCounterService;
    }

    @GetMapping
    public String show(Model model) {
        addFieldAttributes(model);
        model.addAttribute("comments", commentService.getComments(GAME_NAME));
        model.addAttribute("averageRating", ratingService.getAverageRating(GAME_NAME));
        model.addAttribute("bestScores", stepCounterService.getBestScores(GAME_NAME));
        return "index";
    }

    @GetMapping("/new")
    public String newGame() {
        game.restart();
        return "redirect:/connect-four";
    }

    @GetMapping("/field")
    public String playerMove(@RequestParam int column, Model model) {
        if (game.playerMove(column)) {
            saveScoreIfFinished();
        }
        addFieldAttributes(model);
        return "fragments/connectfour :: field";
    }

    @GetMapping("/bot")
    public String botMove(Model model) {
        if (game.botMove()) {
            saveScoreIfFinished();
        }
        addFieldAttributes(model);
        return "fragments/connectfour :: field";
    }

    @PostMapping("/comment")
    public String postComment(@RequestParam String text, Model model) {
        if (!text.isBlank()) {
            commentService.addComment(
                    new Comment(userSession.getPlayerName(), GAME_NAME, text.strip(), new Date(), 0));
        }
        model.addAttribute("comments", commentService.getComments(GAME_NAME));
        return "fragments/connectfour :: comments";
    }

    @PostMapping("/rate")
    public String postRating(@RequestParam int stars, Model model) {
        if (stars >= 1 && stars <= 5) {
            ratingService.setRating(new Rating(userSession.getPlayerName(), GAME_NAME, stars, new Date()));
        }
        model.addAttribute("averageRating", ratingService.getAverageRating(GAME_NAME));
        return "fragments/connectfour :: average-rating";
    }

    private void saveScoreIfFinished() {
        if (game.getState() == FieldState.SOLVED) {
            stepCounterService.addCount(
                    new StepCounter(userSession.getPlayerName(), GAME_NAME, game.getMoveCount(), new Date()));
        }
    }

    private void addFieldAttributes(Model model) {
        model.addAttribute("cells", buildCells());
        model.addAttribute("state", game.getState());
        model.addAttribute("playerTurn", game.isPlayerTurn());
        model.addAttribute("botTurnPending", game.isBotTurnPending());
        model.addAttribute("lastMoveCount", game.getMoveCount());
    }

    private List<List<CellView>> buildCells() {
        Field field = game.getField();
        List<Point> winPositions = field.getWinPositions();
        List<List<CellView>> rows = new ArrayList<>();
        for (int r = 0; r < field.getRowCount(); r++) {
            List<CellView> row = new ArrayList<>();
            for (int c = 0; c < field.getColumnCount(); c++) {
                final int rr = r, cc = c;
                boolean isWin = winPositions.stream().anyMatch(p -> p.x == rr && p.y == cc);
                String image = imageName(field, r, c) + (isWin ? "-win" : "");
                String cssClass = "chip" + (game.isLastMove(r, c) ? " chip-fall" : "");
                row.add(new CellView(image, cssClass, c));
            }
            rows.add(row);
        }
        return rows;
    }

    private String imageName(Field field, int row, int column) {
        return switch (field.getTile(row, column)) {
            case PLAYER_1 -> "counter-red-large";
            case PLAYER_2 -> "counter-yellow-large";
            default -> "empty";
        };
    }
}
