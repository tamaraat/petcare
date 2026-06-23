package bg.softuni.petcare.web;

import bg.softuni.petcare.user.CurrentUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final CurrentUser currentUser;

    public HomeController(CurrentUser currentUser) {
        this.currentUser = currentUser;
    }

    @GetMapping("/")
    public String index(Model model) {

        model.addAttribute("loggedIn", currentUser.isLoggedIn());
        model.addAttribute("username", currentUser.getUsername());

        return "index";
    }
}