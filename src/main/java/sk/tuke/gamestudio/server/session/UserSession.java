package sk.tuke.gamestudio.server.session;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;
import sk.tuke.gamestudio.entity.User;

/**
 * Holds the user logged into the current HTTP session. Extracted into its own
 * component so controllers and templates share one source of truth instead of
 * reaching into each other.
 */
@Component
@SessionScope
public class UserSession {

    /** Name used for actions performed while nobody is logged in. */
    public static final String GUEST_NAME = "guest";

    private User user;

    public void login(User user) {
        this.user = user;
    }

    public void logout() {
        this.user = null;
    }

    public boolean isLogged() {
        return user != null;
    }

    public User getUser() {
        return user;
    }

    /** The logged-in player's name, or {@link #GUEST_NAME} when not logged in. */
    public String getPlayerName() {
        return isLogged() ? user.getLogin() : GUEST_NAME;
    }
}
