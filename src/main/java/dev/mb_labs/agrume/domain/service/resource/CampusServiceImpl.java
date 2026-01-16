package dev.mb_labs.agrume.domain.service.resource;

import dev.mb_labs.agrume.common.exception.resource.CampusDoesNotExistException;
import dev.mb_labs.agrume.domain.model.resource.Campus;
import dev.mb_labs.agrume.data.repository.resource.CampusRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CampusServiceImpl implements CampusService {

    private final CampusRepository cr;

    //constructor Injection instead of @Autowired on field
    public CampusServiceImpl(CampusRepository cr) {
        this.cr = cr;
    }

    @Override
    public List<Campus> getAll() {
        return cr.findAll();
    }

    @Override
    public Campus createCampus(String name, String city) {
        return cr.save(new Campus(name, city, ""));
    }

    @Override
    public Campus getById(int id) {
        return cr.findById(id).orElseThrow(() -> new CampusDoesNotExistException(id));
    }

    @Override
    public Optional<Campus> findById(int id) {
        return cr.findById(id);
    }

    @Override
    public List<Campus> findAll() {
        return cr.findAll();
    }

    @Override
    public Campus save(Campus campus) {
        return cr.save(campus);
    }

    @Override
    public void deleteById(int id) {
        cr.deleteById(id);
    }
}