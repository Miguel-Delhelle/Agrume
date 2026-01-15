package dev.mb_labs.agrume.service.user;

import dev.mb_labs.agrume.model.user.Role;
import dev.mb_labs.agrume.model.user.User;

import java.util.List;

public interface UserService {

    User createUser(Role role, String lastName, String firstName, String email, String clearPassword);
    List<User> findAll();
    User findById(int id);
    User findByEMail(String email);
    List<User> searchByLastName(String lastName);

}