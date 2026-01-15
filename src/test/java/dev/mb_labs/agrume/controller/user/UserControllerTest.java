package dev.mb_labs.agrume.controller.user;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.mb_labs.agrume.data.api.controller.user.UserController;
import dev.mb_labs.agrume.data.api.dto.user.request.RegisterUserRequest;
import dev.mb_labs.agrume.data.api.dto.user.request.PutUserRequest;
import dev.mb_labs.agrume.domain.model.user.Student;
import dev.mb_labs.agrume.domain.model.user.Role;
import dev.mb_labs.agrume.domain.model.user.User;
import dev.mb_labs.agrume.domain.service.user.UserServiceImpl;
import org.junit.jupiter.api.Disabled;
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

@Disabled
@WebMvcTest(UserController.class)
@AutoConfigureMockMvc(addFilters = false)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private UserServiceImpl userServiceImpl;

    // Chemin de base défini dans le contrôleur
    private static final String BASE_URL = "/api/users";

    @Test
    void getAll_ShouldReturnList() throws Exception {
        User u1 = new Student("Nom", "Prenom", "a@a.com", "pass");
        when(userServiceImpl.findAll()).thenReturn(List.of(u1));

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nom").value("Nom"))
                .andExpect(jsonPath("$[0].mail").value("a@a.com"));
    }

    @Test
    void getById_ShouldReturnUser() throws Exception {
        Student u = new Student("Nom", "Prenom", "a@a.com", "pass");
        u.setId(1);
        when(userServiceImpl.findById(1)).thenReturn(u);

        mockMvc.perform(get(BASE_URL + "/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void postUtilisateur_ShouldReturnCreatedUser() throws Exception {
        RegisterUserRequest request = new RegisterUserRequest(
                Role.Student, "Doe", "John", "john@test.com", "password123"
        );
        Student created = new Student("Doe", "John", "john@test.com", "hash");

        when(userServiceImpl.postUtilisateur(any(RegisterUserRequest.class))).thenReturn(created);

        // Attention : Endpoint mappé sur /register dans le contrôleur
        mockMvc.perform(post(BASE_URL + "/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.mail").value("john@test.com"));
    }

    @Test
    void putUtilisateur_ShouldUpdate() throws Exception {
        PutUserRequest request = new PutUserRequest("New", "Name", "new@test.com", "pass");
        Student updated = new Student("New", "Name", "new@test.com", "hash");

        when(userServiceImpl.putUtilisateur(eq(1), any(PutUserRequest.class))).thenReturn(updated);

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