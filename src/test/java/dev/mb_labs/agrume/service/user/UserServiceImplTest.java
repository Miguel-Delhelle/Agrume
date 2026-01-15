package dev.mb_labs.agrume.service.user;

import dev.mb_labs.agrume.domain.model.user.*;
import dev.mb_labs.agrume.domain.service.user.UserServiceImpl;
import dev.mb_labs.agrume.data.api.dto.user.request.PatchUserRequest;
import dev.mb_labs.agrume.data.api.dto.user.request.PutUserRequest;
import dev.mb_labs.agrume.data.api.dto.user.request.RegisterUserRequest;
import dev.mb_labs.agrume.common.exception.auth.EMailAlreadyUsedException;
import dev.mb_labs.agrume.common.exception.user.UserDoesNotExistException;
import dev.mb_labs.agrume.common.exception.user.UserNotFoundException;
import fr.ico.gestico.Models.Utilisateurs.*;
import dev.mb_labs.agrume.data.repository.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository utilisateursRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userServiceImpl;

    // --- Tests createUser (CORRIGÉS : Plus d'interaction DB) ---

    @Test
    void createUser_ShouldReturnEtudiant_WhenRoleIsEtudiant() {
        String rawPwd = "rawPassword";
        String encodedPwd = "encodedPassword";
        when(passwordEncoder.encode(rawPwd)).thenReturn(encodedPwd);

        // SUPPRIMÉ : when(utilisateursRepository.save(...))

        User result = userServiceImpl.createUser(Role.Student, "Doe", "John", "john.doe@univ.fr", rawPwd);

        assertNotNull(result);
        assertInstanceOf(Student.class, result);
        assertEquals("encodedPassword", result.getHashedPassword());

        // SUPPRIMÉ : verify(utilisateursRepository).save(...)
    }

    @Test
    void createUser_ShouldReturnEnseignant_WhenRoleIsEnseignant() {
        when(passwordEncoder.encode(anyString())).thenReturn("hash");

        User result = userServiceImpl.createUser(Role.Professor, "Prof", "X", "prof@univ.fr", "pwd");

        assertInstanceOf(Professor.class, result);
    }

    @Test
    void createUser_ShouldReturnGestionnaire_WhenRoleIsGestionnaire() {
        when(passwordEncoder.encode(anyString())).thenReturn("hash");

        User result = userServiceImpl.createUser(Role.Manager, "Gest", "Y", "gest@univ.fr", "pwd");

        assertInstanceOf(Manager.class, result);
    }

    @Test
    void createUser_ShouldReturnAdministrateur_WhenRoleIsAdministrateur() {
        when(passwordEncoder.encode(anyString())).thenReturn("hash");

        User result = userServiceImpl.createUser(Role.Administrator, "Admin", "Z", "admin@univ.fr", "pwd");

        assertInstanceOf(Administrator.class, result);
    }

    // --- Tests postUtilisateur (DB interaction requise ici) ---

    @Test
    void postUtilisateur_ShouldCallCreateUserAndReturnUtilisateur() {
        RegisterUserRequest request = new RegisterUserRequest(Role.Student, "Nom", "Prenom", "email@test.com", "password");
        when(passwordEncoder.encode("password")).thenReturn("encoded");
        // Ici le save est toujours appelé
        when(utilisateursRepository.save(any(Student.class))).thenAnswer(i -> i.getArgument(0));

        User result = userServiceImpl.postUtilisateur(request);

        assertNotNull(result);
        assertEquals("email@test.com", result.getMail());
        verify(utilisateursRepository).save(any(Student.class));
    }

    @Test
    void postUtilisateur_ShouldThrowMailDejaUtiliseException_WhenDataIntegrityViolationOccurs() {
        RegisterUserRequest request = new RegisterUserRequest(Role.Student, "Nom", "Prenom", "exist@test.com", "password");
        when(passwordEncoder.encode(anyString())).thenReturn("hash");
        doThrow(DataIntegrityViolationException.class).when(utilisateursRepository).save(any(User.class));

        assertThrows(EMailAlreadyUsedException.class, () -> userServiceImpl.postUtilisateur(request));
    }

    // --- Tests findAll ---

    @Test
    void findAll_ShouldReturnListOfUtilisateurs() {
        List<User> users = List.of(
                new Student("E1", "P1", "e1@test.com", "pw"),
                new Professor("E2", "P2", "e2@test.com", "pw")
        );
        when(utilisateursRepository.findAll()).thenReturn(users);

        List<User> result = userServiceImpl.findAll();

        assertEquals(2, result.size());
    }

    // --- Tests findById ---

    @Test
    void findById_ShouldReturnUtilisateur_WhenFound() {
        Student student = new Student("E", "P", "m@m.com", "p");
        student.setId(1);
        when(utilisateursRepository.findById(1)).thenReturn(Optional.of(student));

        User result = userServiceImpl.findById(1);

        assertEquals(1, result.getId());
    }

    @Test
    void findById_ShouldThrowException_WhenNotFound() {
        when(utilisateursRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(UserDoesNotExistException.class, () -> userServiceImpl.findById(99));
    }

    // --- Tests findByMail ---

    @Test
    void findByEMail_ShouldReturnUtilisateur_WhenFound() {
        String mail = "test@test.com";
        Student u = new Student("N", "P", mail, "h");
        when(utilisateursRepository.findByEmail(mail)).thenReturn(Optional.of(u));

        User result = userServiceImpl.findByEMail(mail);

        assertEquals(mail, result.getMail());
    }

    @Test
    void findByEMail_ShouldThrowException_WhenNotFound() {
        String mail = "unknown@test.com";
        when(utilisateursRepository.findByEmail(mail)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userServiceImpl.findByEMail(mail));
    }

    // --- Tests searchByNom ---

    @Test
    void searchByNom_ShouldReturnDistinctUsersFromLastNameAndPrenomMatches() {
        String query = "Jean";
        Student u1 = new Student("Jean", "Dupont", "j.d@test.com", "p");
        Student u2 = new Student("Martin", "Jean", "m.j@test.com", "p");
        Student u3 = new Student("Jean", "Jean", "j.j@test.com", "p");

        when(utilisateursRepository.findByFirstNameContainingIgnoreCase(query)).thenReturn(new ArrayList<>(List.of(u2, u3)));
        when(utilisateursRepository.findByLastNameContainingIgnoreCase(query)).thenReturn(new ArrayList<>(List.of(u1, u3)));

        List<User> result = userServiceImpl.searchByLastName(query);

        assertEquals(3, result.size());
        assertTrue(result.contains(u1));
        assertTrue(result.contains(u2));
        assertTrue(result.contains(u3));
    }

    // --- Tests delete ---

    @Test
    void delete_ShouldCallRepositoryDelete_WhenUserExists() {
        int id = 1;
        Student u = new Student("N", "P", "m", "h");
        when(utilisateursRepository.findById(id)).thenReturn(Optional.of(u));

        userServiceImpl.delete(id);

        verify(utilisateursRepository).delete(u);
    }

    @Test
    void delete_ShouldThrowException_WhenUserDoesNotExist() {
        int id = 99;
        when(utilisateursRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(UserDoesNotExistException.class, () -> userServiceImpl.delete(id));
        verify(utilisateursRepository, never()).delete(any());
    }

    // --- Tests putUtilisateur ---

    @Test
    void putUtilisateur_ShouldUpdateAllFields_WhenProvided() {
        int id = 1;
        Student existing = new Student("Old", "Old", "old@test.com", "oldHash");
        PutUserRequest request = new PutUserRequest("New", "New", "new@test.com", "newClear");

        when(utilisateursRepository.findById(id)).thenReturn(Optional.of(existing));
        when(passwordEncoder.encode("newClear")).thenReturn("newHash");
        when(utilisateursRepository.save(existing)).thenReturn(existing);

        User result = userServiceImpl.putUtilisateur(id, request);

        assertEquals("New", result.getNom());
        assertEquals("New", result.getPrenom());
        assertEquals("new@test.com", result.getMail());
        assertEquals("newHash", result.getHashedPassword());
    }

    @Test
    void putUtilisateur_ShouldNotUpdateFields_WhenNullInRequest() {
        int id = 1;
        Student existing = new Student("Old", "Old", "old@test.com", "oldHash");
        PutUserRequest request = new PutUserRequest(null, null, null, null);

        when(utilisateursRepository.findById(id)).thenReturn(Optional.of(existing));
        when(utilisateursRepository.save(existing)).thenReturn(existing);

        User result = userServiceImpl.putUtilisateur(id, request);

        assertEquals("Old", result.getNom());
        verify(passwordEncoder, never()).encode(any());
    }

    // --- Tests patchUtilisateur ---

    @Test
    void patchUtilisateur_ShouldUpdatePartialFields() {
        int id = 1;
        Student existing = new Student("Old", "Old", "old@test.com", "oldHash");
        PatchUserRequest request = new PatchUserRequest(null, null, "new@test.com", null);

        when(utilisateursRepository.findById(id)).thenReturn(Optional.of(existing));
        when(utilisateursRepository.save(existing)).thenReturn(existing);

        User result = userServiceImpl.patchUtilisateur(id, request);

        assertEquals("Old", result.getNom());
        assertEquals("new@test.com", result.getMail());
        assertEquals("oldHash", result.getHashedPassword());
    }
}