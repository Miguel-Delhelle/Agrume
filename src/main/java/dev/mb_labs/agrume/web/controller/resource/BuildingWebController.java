package dev.mb_labs.agrume.web.controller.resource;

import dev.mb_labs.agrume.domain.model.resource.Building;
import dev.mb_labs.agrume.domain.model.resource.Campus;
import dev.mb_labs.agrume.domain.service.resource.BuildingService;
import dev.mb_labs.agrume.domain.service.resource.CampusService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/buildings")
public class BuildingWebController {

    private final BuildingService buildingService;
    private final CampusService campusService;

    public BuildingWebController(BuildingService buildingService, CampusService campusService) {
        this.buildingService = buildingService;
        this.campusService = campusService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("buildings", buildingService.findAll());
        return "resource/building/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("building", new Building()); //empty building
        model.addAttribute("campuses", campusService.findAll()); //for dropdown
        return "resource/building/form";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        Building building = buildingService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid campus Id:" + id));
        model.addAttribute("building", building);
        model.addAttribute("campuses", campusService.findAll());
        return "resource/building/form";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable int id, Model model) {
        Building building = buildingService.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid Id"));
        model.addAttribute("building", building);
        return "resource/building/detail";
    }

    @GetMapping("/{id}/spaces")
    public String listSpaces(@PathVariable int id, Model model) {
        Building building = buildingService.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid Id"));
        model.addAttribute("building", building);
        model.addAttribute("spaces", building.getSpaces());
        return "resource/building/spaces";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Building building) {
        buildingService.save(building);
        return "redirect:/buildings";
    }

    @PostMapping("/{id}/delete")
    public String deleteBuilding(@PathVariable("id") Integer id) {
        buildingService.deleteById(id);
        return "redirect:/buildings";
    }
}