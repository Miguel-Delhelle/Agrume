package dev.mb_labs.agrume.web.controller.resource;

import dev.mb_labs.agrume.domain.model.resource.*;
import dev.mb_labs.agrume.domain.service.resource.SpaceService;
import dev.mb_labs.agrume.domain.service.resource.BuildingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/spaces")
public class SpaceWebController {

    private final SpaceService spaceService;
    private final BuildingService buildingService;

    public SpaceWebController(SpaceService spaceService, BuildingService buildingService) {
        this.spaceService = spaceService;
        this.buildingService = buildingService;
    }

    @GetMapping
    public String listGrouped(Model model) {
        List<Space> all = spaceService.findAll();
        //grouping for the view
        model.addAttribute("rooms", all.stream().filter(s -> s instanceof Room).collect(Collectors.toList()));
        model.addAttribute("techSpaces", all.stream().filter(s -> s instanceof TechnicalSpace).collect(Collectors.toList()));
        model.addAttribute("circSpaces", all.stream().filter(s -> s instanceof CirculationSpace).collect(Collectors.toList()));
        return "resource/space/list";
    }

    @GetMapping("/rooms")
    public String listRooms(Model model) {
        List<Space> all = spaceService.findAll();
        model.addAttribute("spaces", all.stream().filter(s -> s instanceof Room).collect(Collectors.toList()));
        model.addAttribute("title", "Rooms");
        return "resource/space/simple-list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        //default to Room for simplicity in this prompt, handling polymorphism in forms is complex
        model.addAttribute("space", new Room());
        model.addAttribute("buildings", buildingService.findAll());
        return "resource/space/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("space") Room space) { //binding specifically to Room for now
        spaceService.save(space);
        return "redirect:/spaces";
    }

    @PostMapping("/{id}/delete")
    public String deleteSpace(@PathVariable("id") Integer id) {
        spaceService.deleteById(id);
        return "redirect:/spaces";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        Space space = spaceService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid space Id:" + id));
        model.addAttribute("space", space);
        model.addAttribute("buildings", buildingService.findAll());
        return "resource/space/form";
    }
}