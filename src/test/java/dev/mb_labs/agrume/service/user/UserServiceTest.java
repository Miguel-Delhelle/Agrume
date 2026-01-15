package dev.mb_labs.agrume.service.user;

import dev.mb_labs.agrume.dto.user.to.PatchUtilisateurRequest;
import dev.mb_labs.agrume.dto.user.to.PutUtilisateurRequest;
import dev.mb_labs.agrume.dto.user.to.RegisterUtilisateurRequest;
import dev.mb_labs.agrume.exception.auth.EMailAlreadyUsedException;
import dev.mb_labs.agrume.exception.user.UserDoesNotExistException;
import dev.mb_labs.agrume.exception.user.UserNotFoundException;
import dev.mb_labs.agrume.model.user.*;
import fr.ico.gestico.Models.Utilisateurs.*;
import dev.mb_labs.agrume.repository.user.UserRepository;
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
class UserServiceTest {

    @Mock
    private UserRepository utilisateursRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    // --- Tests createUser (CORRIGÉS : Plus d'interaction DB) ---

    @Test
    void createUser_ShouldReturnEtudiant_WhenRoleIsEtudiant() {
        String rawPwd = "rawPassword";
        String encodedPwd = "encodedPassword";
        when(passwordEncoder.encode(rawPwd)).thenReturn(encodedPwd);

        // SUPPRIMÉ : when(utilisateursRepository.save(...))

        User result = userService.createUser(Role.Student, "Doe", "John", "john.doe@univ.fr", rawPwd);

        assertNotNull(result);
        assertInstanceOf(Student.class, result);
        assertEquals("encodedPassword", result.getHashedPassword());

        // SUPPRIMÉ : verify(utilisateursRepository).save(...)
    }

    @Test
    void createUser_ShouldReturnEnseignant_WhenRoleIsEnseignant() {
        when(passwordEncoder.encode(anyString())).thenReturn("hash");

        User result = userService.createUser(Role.Professor, "Prof", "X", "prof@univ.fr", "pwd");

        assertInstanceOf(Professor.class, result);
    }

    @Test
    void createUser_ShouldReturnGestionnaire_WhenRoleIsGestionnaire() {
        when(passwordEncoder.encode(anyString())).thenReturn("hash");

        User result = userService.createUser(Role.Manager, "Gest", "Y", "gest@univ.fr", "pwd");

        assertInstanceOf(Manager.class, result);
    }

    @Test
    void createUser_ShouldReturnAdministrateur_WhenRoleIsAdministrateur() {
        when(passwordEncoder.encode(anyString())).thenReturn("hash");

        User result = userService.createUser(Role.Administrator, "Admin", "Z", "admin@univ.fr", "pwd");

        assertInstanceOf(Administrator.class, result);
    }

    // --- Tests postUtilisateur (DB interaction requise ici) ---

    @Test
    void postUtilisateur_ShouldCallCreateUserAndReturnUtilisateur() {
        RegisterUtilisateurRequest request = new RegisterUtilisateurRequest(Role.Student, "Nom", "Prenom", "email@test.com", "password");
        when(passwordEncoder.encode("password")).thenReturn("encoded");
        // Ici le save est toujours appelé
        when(utilisateursRepository.save(any(Student.class))).thenAnswer(i -> i.getArgument(0));

        User result = userService.postUtilisateur(request);

        assertNotNull(result);
        assertEquals("email@test.com", result.getMail());
        verify(utilisateursRepository).save(any(Student.class));
    }

    @Test
    void postUtilisateur_ShouldThrowMailDejaUtiliseException_WhenDataIntegrityViolationOccurs() {
        RegisterUtilisateurRequest request = new RegisterUtilisateurRequest(Role.Student, "Nom", "Prenom", "exist@test.com", "password");
        when(passwordEncoder.encode(anyString())).thenReturn("hash");
        doThrow(DataIntegrityViolationException.class).when(utilisateursRepository).save(any(User.class));

        assertThrows(EMailAlreadyUsedException.class, () -> userService.postUtilisateur(request));
    }

    // --- Tests findAll ---

    @Test
    void findAll_ShouldReturnListOfUtilisateurs() {
        List<User> users = List.of(
                new Student("E1", "P1", "e1@test.com", "pw"),
                new Professor("E2", "P2", "e2@test.com", "pw")
        );
        when(utilisateursRepository.findAll()).thenReturn(users);

        List<User> result = userService.findAll();

        assertEquals(2, result.size());
    }

    // --- Tests findById ---

    @Test
    void findById_ShouldReturnUtilisateur_WhenFound() {
        Student student = new Student("E", "P", "m@m.com", "p");
        student.setId(1);
        when(utilisateursRepository.findById(1)).thenReturn(Optional.of(student));

        User result = userService.findById(1);

        assertEquals(1, result.getId());
    }

    @Test
    void findById_ShouldThrowException_WhenNotFound() {
        when(utilisateursRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(UserDoesNotExistException.class, () -> userService.findById(99));
    }

    // --- Tests findByMail ---

    @Test
    void findByMail_ShouldReturnUtilisateur_WhenFound() {
        String mail = "test@test.com";
        Student u = new Student("N", "P", mail, "h");
        when(utilisateursRepository.findByEmail(mail)).thenReturn(Optional.of(u));

        User result = userService.findByMail(mail);

        assertEquals(mail, result.getMail());
    }

    @Test
    void findByMail_ShouldThrowException_WhenNotFound() {
        String mail = "unknown@test.com";
        when(utilisateursRepository.findByEmail(mail)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.findByMail(mail));
    }

    // --- Tests searchByNom ---

    @Test
    void searchByNom_ShouldReturnDistinctUsersFromNomAndPrenomMatches() {
        String query = "Jean";
        Student u1 = new Student("Jean", "Dupont", "j.d@test.com", "p");
        Student u2 = new Student("Martin", "Jean", "m.j@test.com", "p");
        Student u3 = new Student("Jean", "Jean", "j.j@test.com", "p");

        when(utilisateursRepository.findByFirstNameContainingIgnoreCase(query)).thenReturn(new ArrayList<>(List.of(u2, u3)));
        when(utilisateursRepository.findByLastNameContainingIgnoreCase(query)).thenReturn(new ArrayList<>(List.of(u1, u3)));

        List<User> result = userService.searchByNom(query);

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

        userService.delete(id);

        verify(utilisateursRepository).delete(u);
    }

    @Test
    void delete_ShouldThrowException_WhenUserDoesNotExist() {
        int id = 99;
        when(utilisateursRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(UserDoesNotExistException.class, () -> userService.delete(id));
        verify(utilisateursRepository, never()).delete(any());
    }

    // --- Tests putUtilisateur ---

    @Test
    void putUtilisateur_ShouldUpdateAllFields_WhenProvided() {
        int id = 1;
        Student existing = new Student("Old", "Old", "old@test.com", "oldHash");
        PutUtilisateurRequest request = new PutUtilisateurRequest("New", "New", "new@test.com", "newClear");

        when(utilisateursRepository.findById(id)).thenReturn(Optional.of(existing));
        when(passwordEncoder.encode("newClear")).thenReturn("newHash");
        when(utilisateursRepository.save(existing)).thenReturn(existing);

        User result = userService.putUtilisateur(id, request);

        assertEquals("New", result.getNom());
        assertEquals("New", result.getPrenom());
        assertEquals("new@test.com", result.getMail());
        assertEquals("newHash", result.getHashedPassword());
    }

    @Test
    void putUtilisateur_ShouldNotUpdateFields_WhenNullInRequest() {
        int id = 1;
        Student existing = new Student("Old", "Old", "old@test.com", "oldHash");
        PutUtilisateurRequest request = new PutUtilisateurRequest(null, null, null, null);

        when(utilisateursRepository.findById(id)).thenReturn(Optional.of(existing));
        when(utilisateursRepository.save(existing)).thenReturn(existing);

        User result = userService.putUtilisateur(id, request);

        assertEquals("Old", result.getNom());
        verify(passwordEncoder, never()).encode(any());
    }

    // --- Tests patchUtilisateur ---

    @Test
    void patchUtilisateur_ShouldUpdatePartialFields() {
        int id = 1;
        Student existing = new Student("Old", "Old", "old@test.com", "oldHash");
        PatchUtilisateurRequest request = new PatchUtilisateurRequest(null, null, "new@test.com", null);

        when(utilisateursRepository.findById(id)).thenReturn(Optional.of(existing));
        when(utilisateursRepository.save(existing)).thenReturn(existing);

        User result = userService.patchUtilisateur(id, request);

        assertEquals("Old", result.getNom());
        assertEquals("new@test.com", result.getMail());
        assertEquals("oldHash", result.getHashedPassword());
    }
}