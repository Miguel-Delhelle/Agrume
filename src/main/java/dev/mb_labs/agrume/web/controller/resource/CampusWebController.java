package dev.mb_labs.agrume.web.controller.resource;

import dev.mb_labs.agrume.domain.model.resource.Campus;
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

    @GetMapping
    public String listCampuses(Model model) {
        model.addAttribute("campuses", campusService.findAll());
        return "resource/campus/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("campus", new Campus("", "", ""));
        return "resource/campus/form";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        Campus campus = campusService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid campus Id:" + id));
        model.addAttribute("campus", campus);
        return "resource/campus/form";
    }

    @GetMapping("/{id}/buildings")
    public String listBuildings(@PathVariable int id, Model model) {
        Campus campus = campusService.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid Id"));
        model.addAttribute("campus", campus);
        model.addAttribute("buildings", campus.getBuildings());
        return "resource/campus/buildings";
    }

    @PostMapping("/save")
    public String saveCampus(@ModelAttribute("campus") Campus campus) {
        campusService.save(campus);
        return "redirect:/campuses";
    }

    @PostMapping("/{id}/delete")
    public String deleteCampus(@PathVariable("id") Integer id) {
        campusService.deleteById(id);
        return "redirect:/campuses";
    }

}