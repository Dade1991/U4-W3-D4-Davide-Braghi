package epicode.entities;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "gara di atletica")
public class GaraDiAtletica extends Event {
    @Id
    @GeneratedValue
    private UUID athleticMatchId;
    private String atleti;
    private String vincitore;

    public GaraDiAtletica() {
    }

    public GaraDiAtletica(String atleti, String vincitore) {
        this.atleti = atleti;
        this.vincitore = vincitore;
    }

    public String getAtleti() {
        return atleti;
    }

    public void setAtleti(String atleti) {
        this.atleti = atleti;
    }

    public String getVincitore() {
        return vincitore;
    }

    public void setVincitore(String vincitore) {
        this.vincitore = vincitore;
    }

    public UUID getAthleticMatchId() {
        return athleticMatchId;
    }

    @Override
    public String toString() {
        return "Gara Di Atletica Details: {" +
                "athleticMatchId=" + athleticMatchId +
                ", atleti='" + atleti + '\'' +
                ", vincitore='" + vincitore + '\'' +
                '}';
    }
}
