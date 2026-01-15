package dev.mb_labs.agrume.service.user;

import dev.mb_labs.agrume.dto.user.to.PatchUtilisateurRequest;
import dev.mb_labs.agrume.dto.user.to.PutUtilisateurRequest;
import dev.mb_labs.agrume.dto.user.to.RegisterUtilisateurRequest;
import dev.mb_labs.agrume.exception.auth.EMailAlreadyUsedException;
import dev.mb_labs.agrume.exception.user.UserDoesNotExistException;
import dev.mb_labs.agrume.exception.user.UserNotFoundException;
import dev.mb_labs.agrume.model.user.*;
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
    public User createUser(Role role, String nom, String prenom, String mail, String clearPassword){
        String hashedPassword = this.hashPassword(clearPassword);
        return switch (role) {
            case Role.Student -> new Student(nom,prenom,mail,hashedPassword);
            case Role.Manager -> new Manager(nom,prenom,mail,hashedPassword);
            case Role.Professor -> new Professor(nom,prenom,mail,hashedPassword);
            case Role.Administrator -> new Administrator(nom,prenom,mail,hashedPassword);
        };
    }


    @Transactional
    private String hashPassword(String clearPassword){
        return passwordEncoder.encode(clearPassword);
    }

    public List<User> findAll(){
        return new ArrayList<User>(utilisateursRepository.findAll());
    }

    public User findById(int id){
        return utilisateursRepository.findById(id).orElseThrow(()-> new UserDoesNotExistException(id));
    }

    public User findByMail(String mail){
        return utilisateursRepository.findByEmail(mail).orElseThrow(()-> new UserNotFoundException(mail));
    }

    public List<User> searchByNom(String nom) {
        List<User> prenomUsers = utilisateursRepository.findByFirstNameContainingIgnoreCase(nom);
        List<User> nomUsers = utilisateursRepository.findByLastNameContainingIgnoreCase(nom);
        prenomUsers.addAll(nomUsers);
        return prenomUsers.stream().distinct().toList();
    }

    @Transactional
    public void delete(Integer id) {
        User utilisateur = utilisateursRepository.findById(id)
                .orElseThrow(() -> new UserDoesNotExistException(id));
        utilisateursRepository.delete(utilisateur);
    }

    @Transactional
    public User putUtilisateur(Integer id, PutUtilisateurRequest request) {
        User utilisateur = utilisateursRepository.findById(id)
                .orElseThrow(() -> new UserDoesNotExistException(id));
        if (request.nom() != null) utilisateur.setLastName(request.nom());
        if (request.prenom() != null) utilisateur.setFirstName(request.prenom());
        if (request.mail() != null) utilisateur.setEmail(request.mail());
        if (request.clearPassword() != null) utilisateur.setHashedPassword(hashPassword(request.clearPassword()));

        return utilisateursRepository.save(utilisateur);
    }


    @Transactional
    public User patchUtilisateur(Integer id, PatchUtilisateurRequest request) {
        User utilisateur = utilisateursRepository.findById(id)
                .orElseThrow(() -> new UserDoesNotExistException(id));
        if (request.nom() != null) utilisateur.setLastName(request.nom());
        if (request.prenom() != null) utilisateur.setFirstName(request.prenom());
        if (request.mail() != null) utilisateur.setEmail(request.mail());
        if (request.clearPassword() != null) utilisateur.setHashedPassword(hashPassword(request.clearPassword()));

        return utilisateursRepository.save(utilisateur);
    }

    @Transactional
    public User postUtilisateur(RegisterUtilisateurRequest request){
        try {
            User utilisateur = this.createUser(request.role(),request.nom(),request.prenom(),request.mail(),request.clearPassword());
            return utilisateursRepository.save(utilisateur);
        } catch (DataIntegrityViolationException exception){
            throw new EMailAlreadyUsedException(request.mail());
        }
    }
}
