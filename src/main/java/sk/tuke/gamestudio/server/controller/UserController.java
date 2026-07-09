package sk.tuke.gamestudio.server.controller;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.WebApplicationContext;
import sk.tuke.gamestudio.entity.User;

@Controller
@Scope(WebApplicationContext.SCOPE_SESSION)
public class UserController {
    private User loggedUser;

    @GetMapping({"/", "/login"})
    public String loginForm(Model model,
                            @RequestParam(required = false) Boolean error) {
        model.addAttribute("error", Boolean.TRUE.equals(error));
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String login,
                        @RequestParam String passwd) {
        if ("heslo".equals(passwd)) {
            this.loggedUser = new User(login);
            return "redirect:/connect-four";
        }
        return "redirect:/login?error=true";
    }

    @GetMapping("/logout")
    public String logout() {
        this.loggedUser = null;
        return "redirect:/connect-four";
    }

    public User getLoggedUser() { return loggedUser; }
    public boolean isLogged() { return loggedUser != null; }
}
