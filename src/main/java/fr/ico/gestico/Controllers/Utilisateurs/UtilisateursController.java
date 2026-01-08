package fr.ico.gestico.Controllers.Utilisateurs;

import fr.ico.gestico.Dto.Utilisateurs.FromWorld.RegisterUtilisateurRequest;
import fr.ico.gestico.Dto.Utilisateurs.FromWorld.PatchUtilisateurRequest;
import fr.ico.gestico.Dto.Utilisateurs.FromWorld.PutUtilisateurRequest;
import fr.ico.gestico.Dto.Utilisateurs.ToWorld.UtilisateurDTO;
import fr.ico.gestico.Models.Utilisateurs.Utilisateur;
import fr.ico.gestico.Service.Utilisateurs.UtilisateursService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UtilisateursController {

    @Autowired
    private UtilisateursService utilisateursService;

    @GetMapping
    public ResponseEntity<List<UtilisateurDTO>> getAllUsers() {
        List<UtilisateurDTO> allUsers = utilisateursService.findAll().stream().map(UtilisateurDTO::from).toList();
        return ResponseEntity.ok(allUsers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> getUserById(@PathVariable Integer id) {
        Utilisateur utilisateur = utilisateursService.findById(id);
        return ResponseEntity.ok(UtilisateurDTO.from(utilisateur));
    }

    @GetMapping("/search")
    public ResponseEntity<List<UtilisateurDTO>> searchUsers(
            @RequestParam("q") String requete
    ) {
        List<UtilisateurDTO> results = utilisateursService.searchByNom(requete)
                .stream()
                .map(UtilisateurDTO::from)
                .toList();

        return ResponseEntity.ok(results);
    }

    @PostMapping("/register")
    public ResponseEntity<UtilisateurDTO> createUser(@Valid @RequestBody RegisterUtilisateurRequest ir) {
        Utilisateur userCree = utilisateursService.postUtilisateur(ir);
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
            UtilisateurDTO utilisateur = UtilisateurDTO.from(utilisateursService.putUtilisateur (id, put));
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
            UtilisateurDTO utilisateur = UtilisateurDTO.from(utilisateursService.patchUtilisateur (id, patch));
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
            utilisateursService.delete(id);
            return ResponseEntity.noContent().build();
        }
}


