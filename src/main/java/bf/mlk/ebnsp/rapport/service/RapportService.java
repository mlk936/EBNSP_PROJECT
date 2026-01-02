package bf.mlk.ebnsp.rapport.service;

import bf.mlk.ebnsp.model.Intervention;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.*;

@Service
public class RapportService {

    public ByteArrayInputStream genererRapportParIntervention(Intervention i) {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            Font titre = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Font normal = FontFactory.getFont(FontFactory.HELVETICA, 12);

            Paragraph header = new Paragraph("Rapport d’intervention", titre);
            header.setAlignment(Paragraph.ALIGN_CENTER);
            document.add(header);
            document.add(new Paragraph(" ", normal));

            document.add(new Paragraph("Date et heure : " + i.getDateHeure(), normal));
            document.add(new Paragraph("Lieu : " + i.getLieu(), normal));
            document.add(new Paragraph("Type d’intervention : " + i.getTypeIntervention(), normal));
            document.add(new Paragraph("Équipe : " + i.getEquipe(), normal));
            document.add(new Paragraph("Durée : " + i.getDuree() + " minutes", normal));
            document.add(new Paragraph("Statut : " + (i.getStatut() != null ? i.getStatut() : "Non défini"), normal));
            document.add(new Paragraph("Latitude : " + i.getLatitude(), normal));
            document.add(new Paragraph("Longitude : " + i.getLongitude(), normal));
            document.add(new Paragraph("Résultat : " + i.getResultat(), normal));
            document.add(new Paragraph("Description : " + i.getDescription(), normal));
            document.add(new Paragraph(" ")); // espace

            // Afficher la photo si présente
            if (i.getPhoto() != null && !i.getPhoto().isEmpty()) {
                String photoPath = i.getPhoto().replace("\\", "/"); // compatibilité Windows/Linux
                File photoFile = new File(photoPath);
                if (photoFile.exists()) {
                    Image img = Image.getInstance(photoFile.getAbsolutePath());
                    img.scaleToFit(300, 300);
                    img.setAlignment(Image.ALIGN_CENTER);
                    document.add(img);
                } else {
                    document.add(new Paragraph("Photo non trouvée : " + photoPath));
                }
            }

            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la génération du rapport PDF", e);
        }

        return new ByteArrayInputStream(out.toByteArray());
    }
}
