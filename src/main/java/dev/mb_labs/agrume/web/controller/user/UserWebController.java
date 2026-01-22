package dev.mb_labs.agrume.web.controller.user;

import dev.mb_labs.agrume.domain.model.resource.Building;
import dev.mb_labs.agrume.domain.service.user.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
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
        model.addAttribute("users", userService.findAll());
        return "admin/user/list";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable int id, Model model) {
        System.out.println("[AUTH] DELETING USER WITH id = " + id + "...");
        userService.delete(id);
        System.out.println("[AUTH] DONE.");

        return "redirect:/users";
    }
}