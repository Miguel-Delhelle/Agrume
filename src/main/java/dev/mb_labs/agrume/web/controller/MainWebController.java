package dev.mb_labs.agrume.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainWebController {

    @GetMapping("/")
    public String root() {
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String home() {
        return "main/home";
    }

    @GetMapping("/sign-in")
    public String login() {
        return "main/sign-in";
    }

    @GetMapping("/sign-up")
    public String signup() {
        return "main/sign-up";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "main/dashboard";
    }
}