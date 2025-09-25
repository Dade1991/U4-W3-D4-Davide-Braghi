package epicode.entities;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "partita di calcio")
public class partitaDiCalcio extends Event {
    @Id
    @GeneratedValue
    private UUID footballMatchId;
    private String squadraOspite;
    private String squadraTraferta;
    private String squadraVincente;
    private Integer squadraOspiteSCORE;
    private Integer squadraTrasfertaSCORE;

    public partitaDiCalcio() {
    }

    public partitaDiCalcio(String squadraOspite, String squadraTraferta, String squadraVincente, Integer squadraOspiteSCORE, Integer squadraTrasfertaSCORE) {
        this.squadraOspite = squadraOspite;
        this.squadraTraferta = squadraTraferta;
        this.squadraVincente = squadraVincente;
        this.squadraOspiteSCORE = squadraOspiteSCORE;
        this.squadraTrasfertaSCORE = squadraTrasfertaSCORE;
    }

    public String getSquadraOspite() {
        return squadraOspite;
    }

    public void setSquadraOspite(String squadraOspite) {
        this.squadraOspite = squadraOspite;
    }

    public String getSquadraTraferta() {
        return squadraTraferta;
    }

    public void setSquadraTraferta(String squadraTraferta) {
        this.squadraTraferta = squadraTraferta;
    }

    public String getSquadraVincente() {
        return squadraVincente;
    }

    public void setSquadraVincente(String squadraVincente) {
        this.squadraVincente = squadraVincente;
    }

    public Integer getSquadraOspiteSCORE() {
        return squadraOspiteSCORE;
    }

    public void setSquadraOspiteSCORE(Integer squadraOspiteSCORE) {
        this.squadraOspiteSCORE = squadraOspiteSCORE;
    }

    public Integer getSquadraTrasfertaSCORE() {
        return squadraTrasfertaSCORE;
    }

    public void setSquadraTrasfertaSCORE(Integer squadraTrasfertaSCORE) {
        this.squadraTrasfertaSCORE = squadraTrasfertaSCORE;
    }

    public UUID getFootballMatchId() {
        return footballMatchId;
    }

    @Override
    public String toString() {
        return "Partita Di Calcio Details: {" +
                "footballMatchId=" + footballMatchId +
                ", squadraOspite='" + squadraOspite + '\'' +
                ", squadraTraferta='" + squadraTraferta + '\'' +
                ", squadraVincente='" + squadraVincente + '\'' +
                ", squadraOspiteSCORE=" + squadraOspiteSCORE +
                ", squadraTrasfertaSCORE=" + squadraTrasfertaSCORE +
                '}';
    }
}
