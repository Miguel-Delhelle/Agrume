package dev.mb_labs.agrume.service.resource;

import dev.mb_labs.agrume.model.resource.Campus;

import java.util.List;

public interface CampusService {

    List<Campus> getAll();
    Campus createCampus(String name, String city);
    Campus getById(int id);
}
