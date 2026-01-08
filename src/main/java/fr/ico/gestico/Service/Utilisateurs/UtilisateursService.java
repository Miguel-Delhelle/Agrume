package fr.ico.gestico.Service.Utilisateurs;

import fr.ico.gestico.Dto.Utilisateurs.FromWorld.PatchUtilisateurRequest;
import fr.ico.gestico.Dto.Utilisateurs.FromWorld.PutUtilisateurRequest;
import fr.ico.gestico.Dto.Utilisateurs.FromWorld.RegisterUtilisateurRequest;
import fr.ico.gestico.Exception.MailDejaUtiliseException;
import fr.ico.gestico.Exception.UtilisateurNexistePasException;
import fr.ico.gestico.Exception.UtilisateurNonTrouveeException;
import fr.ico.gestico.Models.Utilisateurs.*;
import fr.ico.gestico.Repository.UtilisateursRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UtilisateursService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UtilisateursRepository utilisateursRepository;


    /**
     * Méthode permettant de créer un utilisateur
     *
     * @param role Le role de l'utilisateur
     * @see Role
     * @param clearPassword le mot de passe est haché par la méthode
     * @return Le retour est l'utilisateur créer pa la factory
     */
    public Utilisateur createUser(Role role,String nom, String prenom, String mail, String clearPassword){
        String hashedPassword = this.hashPassword(clearPassword);
        return switch (role) {
            case ETUDIANT -> new Etudiant(nom,prenom,mail,hashedPassword);
            case GESTIONNAIRE -> new Gestionnaire(nom,prenom,mail,hashedPassword);
            case ENSEIGNANT -> new Enseignant(nom,prenom,mail,hashedPassword);
            case ADMINISTRATEUR -> new Administrateur(nom,prenom,mail,hashedPassword);
        };
    }


    @Transactional
    private String hashPassword(String clearPassword){
        return passwordEncoder.encode(clearPassword);
    }

    public List<Utilisateur> findAll(){
        return new ArrayList<Utilisateur>(utilisateursRepository.findAll());
    }

    public Utilisateur findById(int id){
        return utilisateursRepository.findById(id).orElseThrow(()-> new UtilisateurNexistePasException(id));
    }

    public Utilisateur findByMail(String mail){
        return utilisateursRepository.findByMail(mail).orElseThrow(()-> new UtilisateurNonTrouveeException(mail));
    }

    public List<Utilisateur> searchByNom(String nom) {
        List<Utilisateur> prenomUsers = utilisateursRepository.findByPrenomIgnoreCaseContaining(nom);
        List<Utilisateur> nomUsers = utilisateursRepository.findByNomIgnoreCaseContaining(nom);
        prenomUsers.addAll(nomUsers);
        return prenomUsers.stream().distinct().toList();
    }

    @Transactional
    public void delete(Integer id) {
        Utilisateur utilisateur = utilisateursRepository.findById(id)
                .orElseThrow(() -> new UtilisateurNexistePasException(id));
        utilisateursRepository.delete(utilisateur);
    }

    @Transactional
    public Utilisateur putUtilisateur(Integer id, PutUtilisateurRequest request) {
        Utilisateur utilisateur = utilisateursRepository.findById(id)
                .orElseThrow(() -> new UtilisateurNexistePasException(id));
        if (request.nom() != null) utilisateur.setNom(request.nom());
        if (request.prenom() != null) utilisateur.setPrenom(request.prenom());
        if (request.mail() != null) utilisateur.setMail(request.mail());
        if (request.clearPassword() != null) utilisateur.setHashedPassword(hashPassword(request.clearPassword()));

        return utilisateursRepository.save(utilisateur);
    }


    @Transactional
    public Utilisateur patchUtilisateur(Integer id, PatchUtilisateurRequest request) {
        Utilisateur utilisateur = utilisateursRepository.findById(id)
                .orElseThrow(() -> new UtilisateurNexistePasException(id));
        if (request.nom() != null) utilisateur.setNom(request.nom());
        if (request.prenom() != null) utilisateur.setPrenom(request.prenom());
        if (request.mail() != null) utilisateur.setMail(request.mail());
        if (request.clearPassword() != null) utilisateur.setHashedPassword(hashPassword(request.clearPassword()));

        return utilisateursRepository.save(utilisateur);
    }

    @Transactional
    public Utilisateur postUtilisateur(RegisterUtilisateurRequest request){
        try {
            Utilisateur utilisateur = this.createUser(request.role(),request.nom(),request.prenom(),request.mail(),request.clearPassword());
            return utilisateursRepository.save(utilisateur);
        }catch (DataIntegrityViolationException exception){
            throw new MailDejaUtiliseException(request.mail());
        }
    }
}
