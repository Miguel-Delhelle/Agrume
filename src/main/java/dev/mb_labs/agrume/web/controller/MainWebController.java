package dev.mb_labs.agrume.web.controller;

import dev.mb_labs.agrume.domain.model.user.User;
import dev.mb_labs.agrume.domain.service.user.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainWebController {

    private final UserService userService;

    public MainWebController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String root() { return "redirect:/home"; }

    @GetMapping("/home")
    public String home() { return "main/home"; }

    @GetMapping("/sign-in")
    public String login() { return "main/sign-in"; }

    @GetMapping("/sign-up")
    public String signup(Model model) {
        //model.addAttribute("user", new User());
        return "main/sign-up";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute User user, @RequestParam("role") String role) {
        userService.register(user, role);
        return "redirect:/sign-in";
    }

    @GetMapping("/dashboard")
    public String dashboard() { return "main/dashboard"; }
}