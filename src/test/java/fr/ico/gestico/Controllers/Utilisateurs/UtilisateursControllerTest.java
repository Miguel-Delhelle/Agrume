package fr.ico.gestico.Controllers.Utilisateurs;

import com.fasterxml.jackson.databind.ObjectMapper;
import fr.ico.gestico.Dto.Utilisateurs.FromWorld.RegisterUtilisateurRequest;
import fr.ico.gestico.Dto.Utilisateurs.FromWorld.PutUtilisateurRequest;
import fr.ico.gestico.Models.Utilisateurs.Etudiant;
import fr.ico.gestico.Models.Utilisateurs.Role;
import fr.ico.gestico.Models.Utilisateurs.Utilisateur;
import fr.ico.gestico.Service.Utilisateurs.UtilisateursService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UtilisateursController.class)
@AutoConfigureMockMvc(addFilters = false)
class UtilisateursControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private UtilisateursService utilisateursService;

    // Chemin de base défini dans le contrôleur
    private static final String BASE_URL = "/api/users";

    @Test
    void getAll_ShouldReturnList() throws Exception {
        Utilisateur u1 = new Etudiant("Nom", "Prenom", "a@a.com", "pass");
        when(utilisateursService.findAll()).thenReturn(List.of(u1));

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nom").value("Nom"))
                .andExpect(jsonPath("$[0].mail").value("a@a.com"));
    }

    @Test
    void getById_ShouldReturnUser() throws Exception {
        Etudiant u = new Etudiant("Nom", "Prenom", "a@a.com", "pass");
        u.setId(1);
        when(utilisateursService.findById(1)).thenReturn(u);

        mockMvc.perform(get(BASE_URL + "/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void postUtilisateur_ShouldReturnCreatedUser() throws Exception {
        RegisterUtilisateurRequest request = new RegisterUtilisateurRequest(
                Role.ETUDIANT, "Doe", "John", "john@test.com", "password123"
        );
        Etudiant created = new Etudiant("Doe", "John", "john@test.com", "hash");

        when(utilisateursService.postUtilisateur(any(RegisterUtilisateurRequest.class))).thenReturn(created);

        // Attention : Endpoint mappé sur /register dans le contrôleur
        mockMvc.perform(post(BASE_URL + "/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.mail").value("john@test.com"));
    }

    @Test
    void putUtilisateur_ShouldUpdate() throws Exception {
        PutUtilisateurRequest request = new PutUtilisateurRequest("New", "Name", "new@test.com", "pass");
        Etudiant updated = new Etudiant("New", "Name", "new@test.com", "hash");

        when(utilisateursService.putUtilisateur(eq(1), any(PutUtilisateurRequest.class))).thenReturn(updated);

        mockMvc.perform(put(BASE_URL + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isAccepted()) // Contrôleur renvoie ACCEPTED (202)
                .andExpect(jsonPath("$.nom").value("New"));
    }

    @Test
    void delete_ShouldReturnNoContent() throws Exception {
        mockMvc.perform(delete(BASE_URL + "/1"))
                .andExpect(status().isNoContent());
    }
}