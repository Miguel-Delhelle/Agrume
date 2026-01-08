package fr.ico.gestico.Service.Buildings;

import fr.ico.gestico.Exception.CampusNexistePasException;
import fr.ico.gestico.Models.Buildings.Campus;
import fr.ico.gestico.Repository.CampusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CampusService {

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
        return cr.findById(name).orElseThrow(()->new CampusNexistePasException(name));
    }



//    public Campus addCampus(){return new Campus()}
}
