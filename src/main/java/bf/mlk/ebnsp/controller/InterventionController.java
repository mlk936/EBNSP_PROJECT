package bf.mlk.ebnsp.controller;

import bf.mlk.ebnsp.model.Intervention;
import bf.mlk.ebnsp.repository.InterventionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/interventions")
@CrossOrigin(origins = "*")
public class InterventionController {

    private final InterventionRepository repository;
    private static final String UPLOAD_DIR = "uploads/";

    public InterventionController(InterventionRepository repository) {
        this.repository = repository;
    }

    @PostMapping(consumes = {"multipart/form-data"})
    public ResponseEntity<String> enregistrer(
            @RequestParam("photo") MultipartFile photo,
            @RequestParam("lieu") String lieu,
            @RequestParam("typeIntervention") String typeIntervention,
            @RequestParam("equipe") String equipe,
            @RequestParam("description") String description,
            @RequestParam("resultat") String resultat,
            @RequestParam("duree") Integer duree,
            @RequestParam("latitude") Double latitude,
            @RequestParam("longitude") Double longitude,
            @RequestParam("dateHeure") String dateHeure
    ) {
        try {
            // Sauvegarde fichier photo
            if (!photo.isEmpty()) {
                File uploadDir = new File(UPLOAD_DIR);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs();
                }
                String originalFilename = photo.getOriginalFilename();
                String newFileName = System.currentTimeMillis() + "_" + originalFilename;
                Path filePath = Paths.get(UPLOAD_DIR, newFileName);
                Files.write(filePath, photo.getBytes());

                // Création et remplissage de l'entité Intervention
                Intervention intervention = new Intervention();
                intervention.setLieu(lieu);
                intervention.setTypeIntervention(typeIntervention);
                intervention.setEquipe(equipe);
                intervention.setDescription(description);
                intervention.setResultat(resultat);
                intervention.setDuree(duree);
                intervention.setLatitude(latitude);
                intervention.setLongitude(longitude);
                intervention.setDateHeure(dateHeure);
                intervention.setPhoto(filePath.toString());

                repository.save(intervention);
                return ResponseEntity.ok("Intervention enregistrée avec photo");
            } else {
                return ResponseEntity.badRequest().body("Photo manquante");
            }
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Erreur serveur lors de la sauvegarde");
        }
    }

    @GetMapping
    public java.util.List<Intervention> getAll() {
        return repository.findAll();
    }
}
