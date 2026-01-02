package bf.mlk.ebnsp.users.dto;

import java.time.LocalDateTime;
import java.util.List;

public class AdminDto extends UtilisateurDto {

    private List<String> permissions;             // liste des permissions (ex: ["GESTION_UTILISATEURS", "MODERATION"])
    private LocalDateTime dateDerniereConnexion; // date/heure de la dernière connexion

    public AdminDto() {
        super();
    }



    public List<String> getPermissions() {
        return permissions;
    }

    public void setPermissions(List<String> permissions) {
        this.permissions = permissions;
    }

    public LocalDateTime getDateDerniereConnexion() {
        return dateDerniereConnexion;
    }

    public void setDateDerniereConnexion(LocalDateTime dateDerniereConnexion) {
        this.dateDerniereConnexion = dateDerniereConnexion;
    }
}
