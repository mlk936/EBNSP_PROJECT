package bf.mlk.ebnsp.users.service;

import bf.mlk.ebnsp.users.dto.UtilisateurCreateDto;
import bf.mlk.ebnsp.users.dto.UtilisateurDto;
import bf.mlk.ebnsp.users.mapper.UtilisateurMapper;
import bf.mlk.ebnsp.users.model.Utilisateur;
import bf.mlk.ebnsp.users.repository.UtilisateurRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class UtilisateurService {

    @Autowired
    private UtilisateurRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private UtilisateurMapper utilisateurMapper;

    /**
     * Crée un utilisateur (agent ou admin)
     */
    @Transactional
    public UtilisateurDto create(UtilisateurCreateDto dto) {
        // Vérifier unicité de l'email
        if (repo.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Un utilisateur avec cet email existe déjà.");
        }

        // Conversion DTO → Entité
        Utilisateur utilisateur = utilisateurMapper.toEntity(dto);

        // Génération matricule (unique)
        String matricule = genererMatricule();
        utilisateur.setMatricule(matricule);

        // Hachage mot de passe
        utilisateur.setMotDePasse(encoder.encode(dto.getMotDePasse()));

        // Sauvegarde
        utilisateur = repo.save(utilisateur);

        return utilisateurMapper.toDto(utilisateur);
    }

    /**
     * Génère un matricule unique
     */
    private String genererMatricule() {
        return "M-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public UtilisateurDto getById(Long id) {
        Utilisateur utilisateur = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé: " + id));
        return utilisateurMapper.toDto(utilisateur);
    }

    public List<UtilisateurDto> getAll() {
        return repo.findAll().stream()
                .map(utilisateurMapper::toDto)
                .toList();
    }

    @Transactional
    public UtilisateurDto update(Long id, UtilisateurCreateDto dto) {
        Utilisateur exist = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé: " + id));

        exist.setNom(dto.getNom());
        exist.setPrenom(dto.getPrenom());
        exist.setEmail(dto.getEmail());
        exist.setGrade(dto.getGrade());

        if (dto.getMotDePasse() != null && !dto.getMotDePasse().isBlank()) {
            exist.setMotDePasse(encoder.encode(dto.getMotDePasse()));
        }

        exist = repo.save(exist);
        return utilisateurMapper.toDto(exist);
    }

    @Transactional
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new EntityNotFoundException("Utilisateur non trouvé pour suppression.");
        }
        repo.deleteById(id);
    }
}
