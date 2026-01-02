package bf.mlk.ebnsp.users.config;

import bf.mlk.ebnsp.users.model.Admin;
import bf.mlk.ebnsp.users.model.Role; // ⬅️ import enum
import bf.mlk.ebnsp.users.repository.UtilisateurRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initUtilisateur(UtilisateurRepository utilisateurRepository, PasswordEncoder encoder) {
        return args -> {
            String email = "admin@ebnsp.gov";
            if (utilisateurRepository.findByEmail(email).isEmpty()) {
                Admin admin = new Admin();
                admin.setNom("Admin");
                admin.setPrenom("Principal");
                admin.setEmail(email);
                admin.setMotDePasse(encoder.encode("admin123"));
                admin.setRole(Role.ADMIN);
                admin.setGrade("Commandant");
                admin.setMatricule("ADM-0001"); // Ajout matricule obligatoire
                utilisateurRepository.save(admin);
                System.out.println("✅ Admin par défaut créé : " + email);
            }
        };
    }
}
