package dev.mb_labs.agrume.web.controller.user;

import dev.mb_labs.agrume.domain.service.user.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/users")
public class UserWebController {

    private final UserService userService;

    public UserWebController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String list(Model model) {
        //assuming service has findAll()
        model.addAttribute("users", userService.findAll());
        return "admin/user/list";
    }
}