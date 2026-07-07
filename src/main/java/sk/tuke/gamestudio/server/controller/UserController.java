package sk.tuke.gamestudio.server.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import sk.tuke.gamestudio.entity.User;
import sk.tuke.gamestudio.server.session.UserSession;

/**
 * Handles the demo login/logout flow. Authentication is intentionally
 * simplified (a single shared password) - the point of the project is the
 * game and its services, not user management.
 */
@Controller
public class UserController {

    private static final String DEMO_PASSWORD = "heslo";

    private final UserSession userSession;

    public UserController(UserSession userSession) {
        this.userSession = userSession;
    }

    @GetMapping({"/", "/login"})
    public String loginForm(Model model, @RequestParam(required = false) Boolean error) {
        model.addAttribute("error", Boolean.TRUE.equals(error));
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String login, @RequestParam String passwd) {
        if (DEMO_PASSWORD.equals(passwd) && !login.isBlank()) {
            userSession.login(new User(login.strip()));
            return "redirect:/connect-four";
        }
        return "redirect:/login?error=true";
    }

    @GetMapping("/logout")
    public String logout() {
        userSession.logout();
        return "redirect:/connect-four";
    }
}
