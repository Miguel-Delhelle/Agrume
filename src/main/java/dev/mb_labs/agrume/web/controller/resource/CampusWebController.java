package dev.mb_labs.agrume.web.controller.resource;

import dev.mb_labs.agrume.domain.model.resource.Campus; // Using Entity directly for Web MVC
import dev.mb_labs.agrume.domain.service.resource.CampusService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/campuses")
public class CampusWebController {

    private final CampusService campusService;

    public CampusWebController(CampusService campusService) {
        this.campusService = campusService;
    }

    // 1. LIST ALL
    @GetMapping
    public String listCampuses(Model model) {
        model.addAttribute("campuses", campusService.findAll());
        return "resource/campus/list";
    }

    // 2. SHOW CREATE FORM
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        // Pass an empty object to bind form fields to
        model.addAttribute("campus", new Campus("", "", ""));
        return "resource/campus/form";
    }

    // 3. SHOW EDIT FORM
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        Campus campus = campusService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid campus Id:" + id));
        model.addAttribute("campus", campus);
        return "resource/campus/form";
    }

    // 4. SAVE (Create or Update)
    @PostMapping("/save")
    public String saveCampus(@ModelAttribute("campus") Campus campus) {
        // If ID is 0/null, it creates; if ID exists, it updates.
        campusService.save(campus);
        return "redirect:/campuses";
    }

    // 5. DELETE
    @PostMapping("/{id}/delete")
    public String deleteCampus(@PathVariable("id") Integer id) {
        campusService.deleteById(id);
        return "redirect:/campuses";
    }
}