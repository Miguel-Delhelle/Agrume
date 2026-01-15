package dev.mb_labs.agrume.domain.service.Space;

import dev.mb_labs.agrume.domain.model.space.Campus;

import java.util.List;

public interface CampusService {

    List<Campus> getAll();
    Campus createCampus(String name, String city);
    Campus getById(int id);
}
