package dev.mb_labs.agrume.domain.service.user;

import dev.mb_labs.agrume.domain.model.user.Role;
import dev.mb_labs.agrume.domain.model.user.User;

import java.util.List;

public interface UserService {

    User createUser(Role role, String lastName, String firstName, String email, String clearPassword);
    List<User> findAll();
    User findById(int id);
    User findByEMail(String email);
    List<User> searchByLastName(String lastName);
    boolean register(User user, String roleName);
    void delete(Integer id);

}