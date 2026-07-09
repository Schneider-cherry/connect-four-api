package sk.tuke.gamestudio.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.WebApplicationContext;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.entity.StepCounter;
import sk.tuke.gamestudio.game.connectfour.core.Bot;
import sk.tuke.gamestudio.game.connectfour.core.Field;
import sk.tuke.gamestudio.game.connectfour.core.FieldState;
import sk.tuke.gamestudio.game.connectfour.core.TileState;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.StepCounterService;

import java.util.List;
import java.awt.Point;

import java.util.Date;

@Controller
@RequestMapping("/connect-four")
@Scope(WebApplicationContext.SCOPE_SESSION)
public class ConnectFourController {

    private Field field = new Field();
    private final Bot bot = new Bot();

    private int lastMoveRow = -1, lastMoveCol = -1;
    private boolean lastMoveWasPlayer = false;
    private int moveCount = 0;

    @Autowired
    private CommentService    commentService;
    @Autowired
    private RatingService     ratingService;
    @Autowired
    private StepCounterService stepCounterService;
    @Autowired
    private UserController    userController;

    @GetMapping
    public String show(Model model) {
        model.addAttribute("state",          field.getState());
        model.addAttribute("htmlField",      renderField());
        model.addAttribute("comments",       commentService.getComments("connect-four"));
        model.addAttribute("averageRating",  ratingService.getAverageRating("connect-four"));
        model.addAttribute("bestScores",     stepCounterService.getBestScores("connect-four"));
        model.addAttribute("lastMoveCount",  moveCount);
        model.addAttribute("playerTurn", !lastMoveWasPlayer);
        return "index";
    }

    @GetMapping("/new")
    public String newGame() {
        field = new Field();
        lastMoveRow = lastMoveCol = -1;
        moveCount = 0;
        lastMoveWasPlayer = false;
        return "redirect:/connect-four";
    }

    @GetMapping("/field")
    public String playerMove(@RequestParam int column, Model model) {
        TileState[][] before = snapshot();
        if (!field.isColumnFull(column) && field.getState() == FieldState.PLAYING) {
            field.setTile(column, TileState.PLAYER_1);
            moveCount++;
        }
        detectLastMove(before);
        lastMoveWasPlayer = true;
        if (field.getState() == FieldState.SOLVED) {
            stepCounterService.addCount(
                    new StepCounter(currentPlayer(), "connect-four", moveCount, new Date()));
        }
        model.addAttribute("state",         field.getState());
        model.addAttribute("htmlField",     renderField());
        model.addAttribute("lastMoveCount", moveCount);
        model.addAttribute("playerTurn", !lastMoveWasPlayer);
        return "index :: #game-field";
    }

    @GetMapping("/bot")
    public String botMove(Model model) {
        TileState[][] before = snapshot();
        if (field.getState() == FieldState.PLAYING) {
            bot.makeMove(field);
        }
        detectLastMove(before);
        lastMoveWasPlayer = false;
        if (field.getState() == FieldState.SOLVED) {
            stepCounterService.addCount(
                    new StepCounter(currentPlayer(), "connect-four", moveCount, new Date()));
        }
        model.addAttribute("state",         field.getState());
        model.addAttribute("htmlField",     renderField());
        model.addAttribute("lastMoveCount", moveCount);
        model.addAttribute("playerTurn", !lastMoveWasPlayer);
        return "index :: #game-field";
    }

    @PostMapping("/comment")
    public String postComment(@RequestParam String text, Model model) {
        commentService.addComment(new Comment(currentPlayer(), "connect-four", text, new Date(), 0));
        model.addAttribute("comments", commentService.getComments("connect-four"));
        return "fragments/connectfour :: comments";
    }

    @PostMapping("/rate")
    public String postRating(@RequestParam int stars, Model model) {
        ratingService.setRating(new Rating(currentPlayer(), "connect-four", stars, new Date()));
        model.addAttribute("averageRating", ratingService.getAverageRating("connect-four"));
        return "fragments/connectfour :: average-rating";
    }

    private String currentPlayer() {
        return userController.isLogged() ? userController.getLoggedUser().getLogin() : "guest";
    }

    private TileState[][] snapshot() {
        int R = field.getRowCount(), C = field.getColumnCount();
        TileState[][] arr = new TileState[R][C];
        for (int r = 0; r < R; r++)
            for (int c = 0; c < C; c++)
                arr[r][c] = field.getTile(r, c);
        return arr;
    }

    private void detectLastMove(TileState[][] before) {
        lastMoveRow = lastMoveCol = -1;
        for (int r = 0; r < field.getRowCount(); r++)
            for (int c = 0; c < field.getColumnCount(); c++)
                if (before[r][c] == TileState.EMPTY && field.getTile(r, c) != TileState.EMPTY) {
                    lastMoveRow = r;
                    lastMoveCol = c;
                }
    }

    private String renderField() {
        StringBuilder sb = new StringBuilder();
        List<Point> win = field.getWinPositions();

        sb.append("<div id=\"game-field\"><table class=\"game-grid\">");
        for (int r = 0; r < field.getRowCount(); r++) {
            sb.append("<tr>");
            for (int c = 0; c < field.getColumnCount(); c++) {
                boolean isNew = (r == lastMoveRow && c == lastMoveCol);
                final int rr = r, cc = c;
                boolean isWin = win.stream().anyMatch(p -> p.x == rr && p.y == cc);

                String base = imgName(r, c);
                String file = base + (isWin ? "-win" : "") + ".svg";

                String cls = "chip" + (isNew ? " chip-fall" : "");
                sb.append("<td><a hx-get=\"/connect-four/field?column=")
                        .append(c).append("\" hx-target=\"#game-field\" hx-swap=\"outerHTML\">")
                        .append("<img src=\"/images/").append(file).append("\" ")
                        .append("class=\"").append(cls).append("\" ")
                        .append("width=\"90\" height=\"90\"/>")
                        .append("</a></td>");
            }
            sb.append("</tr>");
        }
        sb.append("</table>");

        if (lastMoveWasPlayer && field.getState() == FieldState.PLAYING) {
            sb.append("<div hx-get=\"/connect-four/bot\" ")
                    .append("hx-trigger=\"revealed delay:1s\" ")
                    .append("hx-target=\"#game-field\" hx-swap=\"outerHTML\"></div>");
        }
        sb.append("</div>");
        return sb.toString();
    }


    private String imgName(int row, int col) {
        return switch (field.getTile(row, col)) {
            case PLAYER_1 -> "counter-red-large";
            case PLAYER_2 -> "counter-yellow-large";
            default        -> "empty";
        };
    }
}
