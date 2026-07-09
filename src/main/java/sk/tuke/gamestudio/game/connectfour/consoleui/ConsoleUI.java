package sk.tuke.gamestudio.game.connectfour.consoleui;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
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

import java.util.*;
public class ConsoleUI {
    // COLORS (ANSI)
    private static final String ANSI_RESET  = "\u001B[0m";
    private static final String ANSI_RED    = "\u001B[31m";
    private static final String ANSI_GREEN  = "\u001B[32m";
    private static final String ANSI_YELLOW = "\u001B[33m";
    private static final String ANSI_BLUE   = "\u001B[34m";
    private static final String ANSI_GRAY = "\u001B[90m";

    private String playerName;
    private final Scanner scanner = new Scanner(System.in);

//    private final StepCounterService stepCounterService;
//    private final RatingService ratingService;
//    private final CommentService commentService;
//
//    public ConsoleUI(StepCounterService stepCounterService,
//                     RatingService ratingService,
//                     CommentService commentService) {
//        this.stepCounterService = stepCounterService;
//        this.ratingService = ratingService;
//        this.commentService = commentService;
//    }
    @Autowired
    private StepCounterService stepCounterService;

    @Autowired
    private RatingService ratingService;

    @Autowired
    private CommentService commentService;

    private int playerMoveCount = 0;

    public void play() {
        askPlayerName();
        System.out.println(ANSI_GREEN + "Welcome " + playerName + "! Type "+ANSI_GRAY+"'help'"+ANSI_GREEN+"  for available commands." + ANSI_RESET);

        while (true) {
            System.out.print(ANSI_YELLOW + "> " + ANSI_RESET);
            String command = scanner.nextLine().trim().toLowerCase();

            switch (command) {
                case "help" -> printHelp();
                case "play" -> playGame();
                case "score" -> showResults();
                case "comments" -> showComments();
                case "add_comment" -> promptAddComment();
                case "add_rating" -> promptAddRating();
                case "my_rating" -> showPlayerRating();
                case "avr_rating" -> showAverageRating();
                case "rules" -> showRules();
                case "exit" -> {
                    System.out.println(ANSI_YELLOW + "Bae-bye " + playerName + "! 👋" + ANSI_RESET);
                    return;
                }
                default -> System.out.println(ANSI_RED + "Unknown command. Type " +ANSI_GRAY+"'help'"+ANSI_RED+" to see available options." + ANSI_RESET);
            }
        }
    }

    private void askPlayerName() {
        System.out.print(ANSI_GREEN + "What's your name?\n"+ANSI_YELLOW+"> " + ANSI_RESET);
        this.playerName = scanner.nextLine().trim();
        if (playerName.isEmpty()) {
            playerName = "UnknownPlayer";
        }
    }
    private void showRules() {
        System.out.println(ANSI_BLUE + "\n=== Connect Four - Rules ===" + ANSI_RESET);
        System.out.println(ANSI_GREEN + "Your goal is to connect 4 of your tiles "+ANSI_RESET+"("+ANSI_RED+"X"+ANSI_RESET+")"+ANSI_GREEN+" in a row — vertically, horizontally, or diagonally.\n");
        System.out.println(ANSI_GREEN+"You play against the Bot "+ANSI_RESET+"("+ANSI_BLUE+ "O"+ANSI_RESET +")"+ANSI_GREEN+", turn by turn.\n"+ ANSI_RESET);
        System.out.println(ANSI_GREEN+"To make a move, enter a column number from "+ANSI_RED+"1 "+ANSI_GREEN+"to"+ANSI_RED +" 7"+ANSI_GREEN+", turn by turn.\nLegend:\n"+ ANSI_RESET);
        System.out.println("  " + ANSI_BLUE + ".  " + ANSI_GRAY + "- empty" + ANSI_RESET);
        System.out.println("  " + ANSI_RED + "X  " + ANSI_GRAY + "- your move" + ANSI_RESET);
        System.out.println("  " + ANSI_YELLOW + "O  " + ANSI_GRAY + "- bot move" + ANSI_RESET);
        System.out.println(ANSI_GREEN+"First to connect 4 wins! If the board fills up, it's a draw."+ANSI_RESET);
    }

    private void printHelp() {
        System.out.println(ANSI_BLUE + "Available commands:" + ANSI_RESET);
        System.out.println(ANSI_GREEN+"  play               " +  ANSI_GRAY  + "- Start a new game"+ANSI_RESET);
        System.out.println(ANSI_GREEN+"  score              " +  ANSI_GRAY  + "- View best scores"+ANSI_RESET);
        System.out.println(ANSI_GREEN+"  comments           "+  ANSI_GRAY  +  "- View player comments"+ANSI_RESET);
        System.out.println(ANSI_GREEN+"  add_comment        "+  ANSI_GRAY  +  "- Leave a comment"+ANSI_RESET);
        System.out.println(ANSI_GREEN+"  add_rating         "+  ANSI_GRAY  +  "- Rate the game"+ANSI_RESET);
        System.out.println(ANSI_GREEN+"  my_rating          "+  ANSI_GRAY  +  "- Show your rating"+ANSI_RESET);
        System.out.println(ANSI_GREEN+"  avr_rating         "+  ANSI_GRAY  +  "- Show average rating"+ANSI_RESET);
        System.out.println(ANSI_GREEN+"  rules              "+  ANSI_GRAY  +  "- Show game rules and legend"+ANSI_RESET);
        System.out.println(ANSI_GREEN+"  exit               "+  ANSI_GRAY  +  "- Exit or switch player"+ANSI_RESET);
    }

    private void showResults() {
        List<StepCounter> bestScores = stepCounterService.getBestScores("ConnectFour");
        System.out.println(ANSI_BLUE + "\n--- Best Scores for ConnectFour ---" + ANSI_RESET);
        for (var score : bestScores) {
            System.out.printf(ANSI_GREEN + "Player:" + ANSI_RESET + " " + ANSI_RED + "%s" + ANSI_RESET +
                            ", " + ANSI_GREEN + "Moves:" + ANSI_RESET + " " + ANSI_YELLOW + "%d" + ANSI_RESET + "\n",
                    score.getPlayer(), score.getCounter());
        }
    }

    private void showComments() {
        List<Comment> comments = commentService.getComments("ConnectFour");
        System.out.println(ANSI_BLUE + "--- Recent Comments ---" + ANSI_RESET);
        for (var c : comments) {
            System.out.printf("[" + ANSI_RED + "%s" + ANSI_RESET + "] " +
                        ANSI_GREEN + "%s" + ANSI_RESET + " (" + ANSI_YELLOW + c.getRating() + "/5" + ANSI_RESET + ")\n",
                    c.getPlayer(), c.getComment());
        }
    }

    private void promptAddComment() {
       // System.out.println(">> DEBUG: Adding comment from player = " + playerName);

        System.out.print(ANSI_GREEN + "Enter your comment: " + ANSI_RESET);
        String userComment = scanner.nextLine();

        int lastRating = ratingService.getPlayerRating("ConnectFour", playerName);

        commentService.addComment(new Comment(
                playerName,
                "ConnectFour",
                userComment,
                new Date(),
                lastRating
        ));

        System.out.println(ANSI_YELLOW + "Comment added!" + ANSI_RESET);
    }

    private void promptAddRating() {
        System.out.print(ANSI_GREEN + "Enter rating * [1-5]: " + ANSI_RESET);
        int rating = readInt("");
        if (rating < 1 || rating > 5) {
            System.out.println(ANSI_RED + "Invalid rating. Must be between 1 and 5." + ANSI_RESET);
            return;
        }
        ratingService.setRating(new Rating(playerName, "ConnectFour", rating, new Date()));
        System.out.println(ANSI_YELLOW + "Thanks for your rating!" + ANSI_RESET);
    }

    private void showPlayerRating() {
        int rating = ratingService.getPlayerRating("ConnectFour", playerName);
        System.out.println(ANSI_YELLOW + "Your rating: " + ANSI_GRAY + rating + ANSI_RESET + "/5");
    }

    private void showAverageRating() {
        int avgRating = ratingService.getAverageRating("ConnectFour");
        System.out.println(ANSI_YELLOW + "Average rating: " + ANSI_GRAY + avgRating + ANSI_RESET + "/5");
    }

    public void playGame() {
        Field field = new Field();
        Bot bot = new Bot();
        boolean isPlayerTurn = true;
        playerMoveCount = 0;

        while (field.getState() == FieldState.PLAYING) {
            showField(field);
            if (isPlayerTurn) {
                System.out.print(ANSI_GREEN + "Enter a column (1-7)\n"+ ANSI_YELLOW +"> " + ANSI_RESET);
                int column = readInt("");
                if (column < 1 || column > 7) {
                    System.out.println(ANSI_RED + "Invalid column!" + ANSI_RESET);
                    continue;
                }
                if (field.setTile(column - 1, TileState.PLAYER_1)) {
                    playerMoveCount++;
                    isPlayerTurn = false;
                } else {
                    System.out.println(ANSI_RED + "Column is full or invalid. Try again." + ANSI_RESET);
                }
            } else {
                System.out.println(ANSI_YELLOW + "Bot's turn..." + ANSI_RESET);
                bot.makeMove(field);
                isPlayerTurn = true;
            }
        }

        showField(field);
        displayResult(field, isPlayerTurn);
        saveGameResult(field, isPlayerTurn);
    }

    private void showField(Field field) {
        System.out.println(ANSI_BLUE + "\n >=== Connect-4 ===<" + ANSI_RESET);
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 7; c++) {
                TileState tile = field.getTile(r, c);
                if (tile == TileState.PLAYER_1) {
                    System.out.print(ANSI_RED + " X " + ANSI_RESET);
                } else if (tile == TileState.PLAYER_2) {
                    System.out.print(ANSI_YELLOW + " O " + ANSI_RESET);
                } else {
                    System.out.print(ANSI_GRAY + " . " + ANSI_RESET);
                }
            }
            System.out.println();
        }
        System.out.println(ANSI_BLUE + "\n 1  2  3  4  5  6  7" + ANSI_RESET);
    }

    private void displayResult(Field field, boolean isPlayerTurn) {
        if (field.getState() == FieldState.SOLVED) {
            System.out.println(ANSI_BLUE + "Win! " + (isPlayerTurn ? ANSI_RED + "Bot" : ANSI_GREEN + playerName) +
                    ANSI_BLUE + " won!" + ANSI_RESET);
        } else {
            System.out.println("Draw!");
        }
    }

    private void saveGameResult(Field field, boolean isPlayerTurn) {
        if (field.getState() == FieldState.SOLVED && !isPlayerTurn) {
            var bestScores = stepCounterService.getBestScores("ConnectFour");
            boolean isNewBest = bestScores.stream()
                    .noneMatch(score -> score.getPlayer().equals(playerName) && playerMoveCount >= score.getCounter());
            if (isNewBest) {
                stepCounterService.addCount(new StepCounter(playerName, "ConnectFour", playerMoveCount, new Date()));
                System.out.println(ANSI_BLUE + "🎉 New best score! (" + playerMoveCount + " moves) Saved to DB." + ANSI_RESET);
            } else {
                System.out.println(ANSI_RED + "Your score: " + ANSI_YELLOW + playerMoveCount + ANSI_GREEN + ". Not a new best score." + ANSI_RESET);
            }
        } else {
            System.out.println(ANSI_RED + "You lost." + ANSI_RESET);
        }
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print(ANSI_RED + "Invalid input!\n> " + ANSI_RESET + prompt);
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}
