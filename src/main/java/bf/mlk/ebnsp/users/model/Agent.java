package bf.mlk.ebnsp.users.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "agent")
public class Agent extends Utilisateur {


    @Column
    private String unite;
    public String getUnite() { return unite; }
    public void setUnite(String unite) { this.unite = unite; }
}