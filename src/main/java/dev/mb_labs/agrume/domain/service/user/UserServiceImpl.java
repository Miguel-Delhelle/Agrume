package dev.mb_labs.agrume.domain.service.user;

import dev.mb_labs.agrume.domain.model.user.*;
import dev.mb_labs.agrume.data.api.dto.user.request.PatchUserRequest;
import dev.mb_labs.agrume.data.api.dto.user.request.PutUserRequest;
import dev.mb_labs.agrume.data.api.dto.user.request.RegisterUserRequest;
import dev.mb_labs.agrume.common.exception.auth.EMailAlreadyUsedException;
import dev.mb_labs.agrume.common.exception.user.UserDoesNotExistException;
import dev.mb_labs.agrume.common.exception.user.UserNotFoundException;
import dev.mb_labs.agrume.data.repository.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;


    /**
     * Méthode permettant de créer un utilisateur
     *
     * @param role Le role de l'utilisateur
     * @see Role
     * @param clearPassword le mot de passe est haché par la méthode
     * @return Le retour est l'utilisateur créer pa la factory
     */
    @Override
    public User createUser(Role role, String lastName, String firstName, String email, String clearPassword){
        String hashedPassword = this.hashPassword(clearPassword);
        return switch (role) {
            case Role.Student -> new Student(lastName, firstName, email,hashedPassword);
            case Role.Manager -> new Manager(lastName, firstName, email,hashedPassword);
            case Role.Professor -> new Professor(lastName, firstName, email,hashedPassword);
            case Role.Administrator -> new Administrator(lastName, firstName, email,hashedPassword);
        };
    }


    @Transactional
    private String hashPassword(String clearPassword){
        return passwordEncoder.encode(clearPassword);
    }

    @Override
    public List<User> findAll(){
        return new ArrayList<User>(userRepository.findAll());
    }

    @Override
    public User findById(int id){
        return userRepository.findById(id).orElseThrow(()-> new UserDoesNotExistException(id));
    }

    @Override
    public User findByEMail(String email){
        return userRepository.findByEmail(email).orElseThrow(()-> new UserNotFoundException(email));
    }

    @Override
    public List<User> searchByLastName(String lastName) {
        List<User> prenomUsers = userRepository.findByFirstNameContainingIgnoreCase(lastName);
        List<User> nomUsers = userRepository.findByLastNameContainingIgnoreCase(lastName);
        prenomUsers.addAll(nomUsers);
        return prenomUsers.stream().distinct().toList();
    }

    @Transactional
    public void delete(Integer id) {
        User utilisateur = userRepository.findById(id)
                .orElseThrow(() -> new UserDoesNotExistException(id));
        userRepository.delete(utilisateur);
    }

    @Transactional
    public User putUtilisateur(Integer id, PutUserRequest request) {
        User utilisateur = userRepository.findById(id)
                .orElseThrow(() -> new UserDoesNotExistException(id));
        if (request.nom() != null) utilisateur.setLastName(request.nom());
        if (request.prenom() != null) utilisateur.setFirstName(request.prenom());
        if (request.mail() != null) utilisateur.setEmail(request.mail());
        if (request.clearPassword() != null) utilisateur.setHashedPassword(hashPassword(request.clearPassword()));

        return userRepository.save(utilisateur);
    }


    @Transactional
    public User patchUtilisateur(Integer id, PatchUserRequest request) {
        User utilisateur = userRepository.findById(id)
                .orElseThrow(() -> new UserDoesNotExistException(id));
        if (request.nom() != null) utilisateur.setLastName(request.nom());
        if (request.prenom() != null) utilisateur.setFirstName(request.prenom());
        if (request.mail() != null) utilisateur.setEmail(request.mail());
        if (request.clearPassword() != null) utilisateur.setHashedPassword(hashPassword(request.clearPassword()));

        return userRepository.save(utilisateur);
    }

    @Transactional
    public User postUtilisateur(RegisterUserRequest request){
        try {
            User utilisateur = this.createUser(request.role(),request.nom(),request.prenom(),request.mail(),request.clearPassword());
            return userRepository.save(utilisateur);
        } catch (DataIntegrityViolationException exception){
            throw new EMailAlreadyUsedException(request.mail());
        }
    }


    @Override
    public boolean register(User formUser, String roleName) {
        Role roleEnum;

        System.out.println(formUser);
        try {
            roleEnum = Role.valueOf(roleName);
        } catch (IllegalArgumentException | NullPointerException e) {
            roleEnum = Role.Student;
        }

        //use existing factory to ensure correct Subclass (Student/Manager/etc) is instantiated
        //note: formUser.getHashedPassword() contains the cleartext from the form binding
        User correctInstance = this.createUser(
                roleEnum,
                formUser.getLastName(),
                formUser.getFirstName(),
                formUser.getEmail(),
                formUser.getHashedPassword()
        );

        System.out.println(correctInstance);

        userRepository.save(correctInstance);
        return true;
    }
}