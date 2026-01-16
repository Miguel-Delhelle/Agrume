package dev.mb_labs.agrume.data.api.controller.user;

import dev.mb_labs.agrume.data.api.dto.user.request.RegisterUserRequest;
import dev.mb_labs.agrume.data.api.dto.user.request.PatchUserRequest;
import dev.mb_labs.agrume.data.api.dto.user.request.PutUserRequest;
import dev.mb_labs.agrume.data.api.dto.user.response.UserDTO;
import dev.mb_labs.agrume.domain.model.user.User;
import dev.mb_labs.agrume.domain.service.user.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserServiceImpl userServiceImpl;

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<UserDTO> allUsers = userServiceImpl.findAll().stream().map(UserDTO::from).toList();
        return ResponseEntity.ok(allUsers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Integer id) {
        User user = userServiceImpl.findById(id);
        return ResponseEntity.ok(UserDTO.from(user));
    }

    @GetMapping("/search")
    public ResponseEntity<List<UserDTO>> searchUsers(
            @RequestParam("q") String requete
    ) {
        List<UserDTO> results = userServiceImpl.searchByLastName(requete)
                .stream()
                .map(UserDTO::from)
                .toList();

        return ResponseEntity.ok(results);
    }

    @PostMapping("/register")
    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody RegisterUserRequest ir) {
        User userCree = userServiceImpl.postUtilisateur(ir);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(UserDTO.from(userCree));
        }

//    /* =======================
//       PUT (remplacement complet)
//       ======================= */

         //PUT /api/users/{id}
        @PutMapping("/{id}")
        public ResponseEntity<UserDTO> updateUser(@PathVariable Integer id, @RequestBody PutUserRequest put) {
            UserDTO utilisateur = UserDTO.from(userServiceImpl.putUtilisateur (id, put));
            return ResponseEntity
                    .status(HttpStatus.ACCEPTED)
                    .body(utilisateur);
        }

//    /* =======================
//       PATCH (mise à jour partielle)
//       ======================= */
//
//        // PATCH /api/users/{id}
        @PatchMapping("/{id}")
        public ResponseEntity<UserDTO> patchUser(@PathVariable Integer id, @Valid @RequestBody PatchUserRequest patch){
            UserDTO utilisateur = UserDTO.from(userServiceImpl.patchUtilisateur (id, patch));
            return ResponseEntity
                    .status(HttpStatus.ACCEPTED)
                    .body(utilisateur);
        }
//
//    /* =======================
//       DELETE
//       ======================= */
//
        // DELETE /api/users/{id}
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
            userServiceImpl.delete(id);
            return ResponseEntity.noContent().build();
        }
}


