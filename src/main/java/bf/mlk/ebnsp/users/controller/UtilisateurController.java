package bf.mlk.ebnsp.users.controller;

import bf.mlk.ebnsp.users.dto.UtilisateurCreateDto;
import bf.mlk.ebnsp.users.dto.UtilisateurDto;
import bf.mlk.ebnsp.users.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
@CrossOrigin
public class UtilisateurController {

    @Autowired
    private UtilisateurService service;

    /**
     * Liste tous les utilisateurs
     */
    @GetMapping
    public ResponseEntity<List<UtilisateurDto>> list() {
        List<UtilisateurDto> utilisateurs = service.getAll();
        return ResponseEntity.ok(utilisateurs);
    }

    /**
     * Récupère un utilisateur par son ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurDto> get(@PathVariable Long id) {
        UtilisateurDto utilisateur = service.getById(id);
        return ResponseEntity.ok(utilisateur);
    }

    /**
     * Crée un utilisateur (Agent ou Admin) selon le rôle spécifié
     */
    @PostMapping
    //@PreAuthorize("hasRole('ADMIN')") // Seuls les admins peuvent créer d'autres utilisateurs
    public ResponseEntity<UtilisateurDto> create(@RequestBody UtilisateurCreateDto dto) {
        UtilisateurDto created = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Met à jour un utilisateur existant
     */
    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurDto> update(@PathVariable Long id, @RequestBody UtilisateurCreateDto dto) {
        UtilisateurDto updated = service.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    /**
     * Supprime un utilisateur
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
