package bf.mlk.ebnsp.users.controller;

import bf.mlk.ebnsp.users.model.Utilisateur;
import bf.mlk.ebnsp.users.repository.UtilisateurRepository;
import bf.mlk.ebnsp.users.security.JwtTokenProvider;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mobile/auth")
public class MobileAuthController {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public MobileAuthController(UtilisateurRepository utilisateurRepository,
                                PasswordEncoder passwordEncoder,
                                JwtTokenProvider jwtTokenProvider) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginMobile(@RequestBody LoginRequest loginRequest) {
        System.out.println("🔐 Requête de connexion reçue : " +
                loginRequest.getEmail() + " / " + loginRequest.getMotDePasse());

        Optional<Utilisateur> utilisateurOpt = utilisateurRepository.findByEmail(loginRequest.getEmail());

        if (utilisateurOpt.isEmpty()) {
            System.out.println("❌ Utilisateur non trouvé pour l'email : " + loginRequest.getEmail());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Utilisateur non trouvé");
        }

        Utilisateur utilisateur = utilisateurOpt.get();

        if (!passwordEncoder.matches(loginRequest.getMotDePasse(), utilisateur.getMotDePasse())) {
            System.out.println("❌ Mot de passe incorrect pour : " + utilisateur.getEmail());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Mot de passe incorrect");
        }

        // Génération du token JWT
        String token = jwtTokenProvider.generateToken(
                new org.springframework.security.core.userdetails.User(
                        utilisateur.getEmail(),
                        utilisateur.getMotDePasse(),
                        List.of() // ajouter les rôles si besoin
                )
        );

        System.out.println("✅ Authentification réussie pour : " + utilisateur.getEmail());

        return ResponseEntity.ok(new LoginResponse(token));
    }

    // DTO de réception
    public static class LoginRequest {
        private String email;
        private String motDePasse;

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getMotDePasse() {
            return motDePasse;
        }

        public void setMotDePasse(String motDePasse) {
            this.motDePasse = motDePasse;
        }
    }

    // DTO de réponse
    public static class LoginResponse {
        private String token;

        public LoginResponse(String token) {
            this.token = token;
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }
    }
}
