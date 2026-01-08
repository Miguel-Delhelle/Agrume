package fr.ico.gestico.Service.Utilisateurs;

import fr.ico.gestico.Dto.Utilisateurs.FromWorld.PatchUtilisateurRequest;
import fr.ico.gestico.Dto.Utilisateurs.FromWorld.PutUtilisateurRequest;
import fr.ico.gestico.Dto.Utilisateurs.FromWorld.RegisterUtilisateurRequest;
import fr.ico.gestico.Exception.MailDejaUtiliseException;
import fr.ico.gestico.Exception.UtilisateurNexistePasException;
import fr.ico.gestico.Exception.UtilisateurNonTrouveeException;
import fr.ico.gestico.Models.Utilisateurs.*;
import fr.ico.gestico.Repository.UtilisateursRepository;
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
class UtilisateursServiceTest {

    @Mock
    private UtilisateursRepository utilisateursRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UtilisateursService utilisateursService;

    // --- Tests createUser (CORRIGÉS : Plus d'interaction DB) ---

    @Test
    void createUser_ShouldReturnEtudiant_WhenRoleIsEtudiant() {
        String rawPwd = "rawPassword";
        String encodedPwd = "encodedPassword";
        when(passwordEncoder.encode(rawPwd)).thenReturn(encodedPwd);

        // SUPPRIMÉ : when(utilisateursRepository.save(...))

        Utilisateur result = utilisateursService.createUser(Role.ETUDIANT, "Doe", "John", "john.doe@univ.fr", rawPwd);

        assertNotNull(result);
        assertInstanceOf(Etudiant.class, result);
        assertEquals("encodedPassword", result.getHashedPassword());

        // SUPPRIMÉ : verify(utilisateursRepository).save(...)
    }

    @Test
    void createUser_ShouldReturnEnseignant_WhenRoleIsEnseignant() {
        when(passwordEncoder.encode(anyString())).thenReturn("hash");

        Utilisateur result = utilisateursService.createUser(Role.ENSEIGNANT, "Prof", "X", "prof@univ.fr", "pwd");

        assertInstanceOf(Enseignant.class, result);
    }

    @Test
    void createUser_ShouldReturnGestionnaire_WhenRoleIsGestionnaire() {
        when(passwordEncoder.encode(anyString())).thenReturn("hash");

        Utilisateur result = utilisateursService.createUser(Role.GESTIONNAIRE, "Gest", "Y", "gest@univ.fr", "pwd");

        assertInstanceOf(Gestionnaire.class, result);
    }

    @Test
    void createUser_ShouldReturnAdministrateur_WhenRoleIsAdministrateur() {
        when(passwordEncoder.encode(anyString())).thenReturn("hash");

        Utilisateur result = utilisateursService.createUser(Role.ADMINISTRATEUR, "Admin", "Z", "admin@univ.fr", "pwd");

        assertInstanceOf(Administrateur.class, result);
    }

    // --- Tests postUtilisateur (DB interaction requise ici) ---

    @Test
    void postUtilisateur_ShouldCallCreateUserAndReturnUtilisateur() {
        RegisterUtilisateurRequest request = new RegisterUtilisateurRequest(Role.ETUDIANT, "Nom", "Prenom", "email@test.com", "password");
        when(passwordEncoder.encode("password")).thenReturn("encoded");
        // Ici le save est toujours appelé
        when(utilisateursRepository.save(any(Etudiant.class))).thenAnswer(i -> i.getArgument(0));

        Utilisateur result = utilisateursService.postUtilisateur(request);

        assertNotNull(result);
        assertEquals("email@test.com", result.getMail());
        verify(utilisateursRepository).save(any(Etudiant.class));
    }

    @Test
    void postUtilisateur_ShouldThrowMailDejaUtiliseException_WhenDataIntegrityViolationOccurs() {
        RegisterUtilisateurRequest request = new RegisterUtilisateurRequest(Role.ETUDIANT, "Nom", "Prenom", "exist@test.com", "password");
        when(passwordEncoder.encode(anyString())).thenReturn("hash");
        doThrow(DataIntegrityViolationException.class).when(utilisateursRepository).save(any(Utilisateur.class));

        assertThrows(MailDejaUtiliseException.class, () -> utilisateursService.postUtilisateur(request));
    }

    // --- Tests findAll ---

    @Test
    void findAll_ShouldReturnListOfUtilisateurs() {
        List<Utilisateur> users = List.of(
                new Etudiant("E1", "P1", "e1@test.com", "pw"),
                new Enseignant("E2", "P2", "e2@test.com", "pw")
        );
        when(utilisateursRepository.findAll()).thenReturn(users);

        List<Utilisateur> result = utilisateursService.findAll();

        assertEquals(2, result.size());
    }

    // --- Tests findById ---

    @Test
    void findById_ShouldReturnUtilisateur_WhenFound() {
        Etudiant etudiant = new Etudiant("E", "P", "m@m.com", "p");
        etudiant.setId(1);
        when(utilisateursRepository.findById(1)).thenReturn(Optional.of(etudiant));

        Utilisateur result = utilisateursService.findById(1);

        assertEquals(1, result.getId());
    }

    @Test
    void findById_ShouldThrowException_WhenNotFound() {
        when(utilisateursRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(UtilisateurNexistePasException.class, () -> utilisateursService.findById(99));
    }

    // --- Tests findByMail ---

    @Test
    void findByMail_ShouldReturnUtilisateur_WhenFound() {
        String mail = "test@test.com";
        Etudiant u = new Etudiant("N", "P", mail, "h");
        when(utilisateursRepository.findByMail(mail)).thenReturn(Optional.of(u));

        Utilisateur result = utilisateursService.findByMail(mail);

        assertEquals(mail, result.getMail());
    }

    @Test
    void findByMail_ShouldThrowException_WhenNotFound() {
        String mail = "unknown@test.com";
        when(utilisateursRepository.findByMail(mail)).thenReturn(Optional.empty());

        assertThrows(UtilisateurNonTrouveeException.class, () -> utilisateursService.findByMail(mail));
    }

    // --- Tests searchByNom ---

    @Test
    void searchByNom_ShouldReturnDistinctUsersFromNomAndPrenomMatches() {
        String query = "Jean";
        Etudiant u1 = new Etudiant("Jean", "Dupont", "j.d@test.com", "p");
        Etudiant u2 = new Etudiant("Martin", "Jean", "m.j@test.com", "p");
        Etudiant u3 = new Etudiant("Jean", "Jean", "j.j@test.com", "p");

        when(utilisateursRepository.findByPrenomIgnoreCaseContaining(query)).thenReturn(new ArrayList<>(List.of(u2, u3)));
        when(utilisateursRepository.findByNomIgnoreCaseContaining(query)).thenReturn(new ArrayList<>(List.of(u1, u3)));

        List<Utilisateur> result = utilisateursService.searchByNom(query);

        assertEquals(3, result.size());
        assertTrue(result.contains(u1));
        assertTrue(result.contains(u2));
        assertTrue(result.contains(u3));
    }

    // --- Tests delete ---

    @Test
    void delete_ShouldCallRepositoryDelete_WhenUserExists() {
        int id = 1;
        Etudiant u = new Etudiant("N", "P", "m", "h");
        when(utilisateursRepository.findById(id)).thenReturn(Optional.of(u));

        utilisateursService.delete(id);

        verify(utilisateursRepository).delete(u);
    }

    @Test
    void delete_ShouldThrowException_WhenUserDoesNotExist() {
        int id = 99;
        when(utilisateursRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(UtilisateurNexistePasException.class, () -> utilisateursService.delete(id));
        verify(utilisateursRepository, never()).delete(any());
    }

    // --- Tests putUtilisateur ---

    @Test
    void putUtilisateur_ShouldUpdateAllFields_WhenProvided() {
        int id = 1;
        Etudiant existing = new Etudiant("Old", "Old", "old@test.com", "oldHash");
        PutUtilisateurRequest request = new PutUtilisateurRequest("New", "New", "new@test.com", "newClear");

        when(utilisateursRepository.findById(id)).thenReturn(Optional.of(existing));
        when(passwordEncoder.encode("newClear")).thenReturn("newHash");
        when(utilisateursRepository.save(existing)).thenReturn(existing);

        Utilisateur result = utilisateursService.putUtilisateur(id, request);

        assertEquals("New", result.getNom());
        assertEquals("New", result.getPrenom());
        assertEquals("new@test.com", result.getMail());
        assertEquals("newHash", result.getHashedPassword());
    }

    @Test
    void putUtilisateur_ShouldNotUpdateFields_WhenNullInRequest() {
        int id = 1;
        Etudiant existing = new Etudiant("Old", "Old", "old@test.com", "oldHash");
        PutUtilisateurRequest request = new PutUtilisateurRequest(null, null, null, null);

        when(utilisateursRepository.findById(id)).thenReturn(Optional.of(existing));
        when(utilisateursRepository.save(existing)).thenReturn(existing);

        Utilisateur result = utilisateursService.putUtilisateur(id, request);

        assertEquals("Old", result.getNom());
        verify(passwordEncoder, never()).encode(any());
    }

    // --- Tests patchUtilisateur ---

    @Test
    void patchUtilisateur_ShouldUpdatePartialFields() {
        int id = 1;
        Etudiant existing = new Etudiant("Old", "Old", "old@test.com", "oldHash");
        PatchUtilisateurRequest request = new PatchUtilisateurRequest(null, null, "new@test.com", null);

        when(utilisateursRepository.findById(id)).thenReturn(Optional.of(existing));
        when(utilisateursRepository.save(existing)).thenReturn(existing);

        Utilisateur result = utilisateursService.patchUtilisateur(id, request);

        assertEquals("Old", result.getNom());
        assertEquals("new@test.com", result.getMail());
        assertEquals("oldHash", result.getHashedPassword());
    }
}