package bf.mlk.ebnsp.users.repository;

import bf.mlk.ebnsp.users.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    // Pour l'authentification ou récupération
    Optional<Utilisateur> findByEmail(String email);

    // Pour vérifier si un utilisateur existe déjà avec cet email
    boolean existsByEmail(String email);
}
