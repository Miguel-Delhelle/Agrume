package dev.mb_labs.agrume.controller.user;

import dev.mb_labs.agrume.dto.user.to.RegisterUtilisateurRequest;
import dev.mb_labs.agrume.dto.user.to.PatchUtilisateurRequest;
import dev.mb_labs.agrume.dto.user.to.PutUtilisateurRequest;
import dev.mb_labs.agrume.dto.user.from.UtilisateurDTO;
import dev.mb_labs.agrume.model.user.User;
import dev.mb_labs.agrume.service.user.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UtilisateursController {

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<UtilisateurDTO>> getAllUsers() {
        List<UtilisateurDTO> allUsers = userService.findAll().stream().map(UtilisateurDTO::from).toList();
        return ResponseEntity.ok(allUsers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> getUserById(@PathVariable Integer id) {
        User user = userService.findById(id);
        return ResponseEntity.ok(UtilisateurDTO.from(user));
    }

    @GetMapping("/search")
    public ResponseEntity<List<UtilisateurDTO>> searchUsers(
            @RequestParam("q") String requete
    ) {
        List<UtilisateurDTO> results = userService.searchByNom(requete)
                .stream()
                .map(UtilisateurDTO::from)
                .toList();

        return ResponseEntity.ok(results);
    }

    @PostMapping("/register")
    public ResponseEntity<UtilisateurDTO> createUser(@Valid @RequestBody RegisterUtilisateurRequest ir) {
        User userCree = userService.postUtilisateur(ir);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(UtilisateurDTO.from(userCree));
        }

//    /* =======================
//       PUT (remplacement complet)
//       ======================= */

         //PUT /api/users/{id}
        @PutMapping("/{id}")
        public ResponseEntity<UtilisateurDTO> updateUser(@PathVariable Integer id,@RequestBody PutUtilisateurRequest put) {
            UtilisateurDTO utilisateur = UtilisateurDTO.from(userService.putUtilisateur (id, put));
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
        public ResponseEntity<UtilisateurDTO> patchUser(@PathVariable Integer id, @Valid @RequestBody PatchUtilisateurRequest patch){
            UtilisateurDTO utilisateur = UtilisateurDTO.from(userService.patchUtilisateur (id, patch));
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
            userService.delete(id);
            return ResponseEntity.noContent().build();
        }
}


