package bf.mlk.ebnsp.rapport.controller;

import bf.mlk.ebnsp.model.Intervention;
import bf.mlk.ebnsp.repository.InterventionRepository;
import bf.mlk.ebnsp.rapport.service.RapportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;

@RestController
@RequestMapping("/api/rapports")
@CrossOrigin(origins = "*")
public class RapportController {

    private final RapportService rapportService;
    private final InterventionRepository interventionRepository;

    public RapportController(RapportService rapportService, InterventionRepository interventionRepository) {
        this.rapportService = rapportService;
        this.interventionRepository = interventionRepository;
    }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> genererRapport(@PathVariable Long id) {
        Intervention intervention = interventionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Intervention non trouvée"));

        ByteArrayInputStream bis = rapportService.genererRapportParIntervention(intervention);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "inline; filename=rapport_intervention_" + id + ".pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(bis.readAllBytes());
    }
}
