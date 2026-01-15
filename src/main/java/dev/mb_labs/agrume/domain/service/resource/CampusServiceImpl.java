package dev.mb_labs.agrume.domain.service.resource;

import dev.mb_labs.agrume.common.exception.resource.CampusDoesNotExistException;
import dev.mb_labs.agrume.domain.model.resource.Campus;
import dev.mb_labs.agrume.data.repository.resource.CampusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CampusServiceImpl implements CampusService {

    @Autowired
    CampusRepository cr;

    @Override
    public List<Campus> getAll(){
        return cr.findAll();
    }

    @Override
    public Campus createCampus(String name, String city){
        //...
        return null;
    }

    @Override
    public Campus getById(int id){
        return cr.findById(id).orElseThrow(()->new CampusDoesNotExistException(id));
    }

}
