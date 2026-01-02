package bf.mlk.ebnsp.users.dto;

public class AgentDto extends UtilisateurDto {
    private String matricule;
    private String unite;

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getUnite() {
        return unite;
    }

    public void setUnite(String unite) {
        this.unite = unite;
    }
}
