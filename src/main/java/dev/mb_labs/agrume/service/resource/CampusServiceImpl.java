package dev.mb_labs.agrume.service.resource;

import dev.mb_labs.agrume.exception.resource.CampusDoesNotExistException;
import dev.mb_labs.agrume.model.resource.Campus;
import dev.mb_labs.agrume.repository.resource.CampusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CampusServiceImpl {

    @Autowired
    CampusRepository cr;

    public List<Campus> getAll(){
        return cr.findAll();
    }

    public Campus createCampus(String nomCampus, String nomVille){
        return new Campus(nomCampus,nomVille);
        // Mettre localisation dynamique
    };



    public Campus getBy(String name){
        return cr.findById(name).orElseThrow(()->new CampusDoesNotExistException(name));
    }



//    public Campus addCampus(){return new Campus()}
}
