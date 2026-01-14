package dev.mb_labs.agrume.service.user;

import dev.mb_labs.agrume.dto.user.to.PatchUtilisateurRequest;
import dev.mb_labs.agrume.dto.user.to.PutUtilisateurRequest;
import dev.mb_labs.agrume.dto.user.to.RegisterUtilisateurRequest;
import dev.mb_labs.agrume.exception.auth.EMailAlreadyUsedException;
import dev.mb_labs.agrume.exception.user.UserDoesNotExistException;
import dev.mb_labs.agrume.exception.user.UserNotFoundException;
import dev.mb_labs.agrume.repository.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository utilisateursRepository;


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
        return utilisateursRepository.findById(id).orElseThrow(()-> new UserDoesNotExistException(id));
    }

    public Utilisateur findByMail(String mail){
        return utilisateursRepository.findByMail(mail).orElseThrow(()-> new UserNotFoundException(mail));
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
                .orElseThrow(() -> new UserDoesNotExistException(id));
        utilisateursRepository.delete(utilisateur);
    }

    @Transactional
    public Utilisateur putUtilisateur(Integer id, PutUtilisateurRequest request) {
        Utilisateur utilisateur = utilisateursRepository.findById(id)
                .orElseThrow(() -> new UserDoesNotExistException(id));
        if (request.nom() != null) utilisateur.setNom(request.nom());
        if (request.prenom() != null) utilisateur.setPrenom(request.prenom());
        if (request.mail() != null) utilisateur.setMail(request.mail());
        if (request.clearPassword() != null) utilisateur.setHashedPassword(hashPassword(request.clearPassword()));

        return utilisateursRepository.save(utilisateur);
    }


    @Transactional
    public Utilisateur patchUtilisateur(Integer id, PatchUtilisateurRequest request) {
        Utilisateur utilisateur = utilisateursRepository.findById(id)
                .orElseThrow(() -> new UserDoesNotExistException(id));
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
            throw new EMailAlreadyUsedException(request.mail());
        }
    }
}
