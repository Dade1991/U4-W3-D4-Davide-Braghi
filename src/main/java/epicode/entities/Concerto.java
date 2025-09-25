package epicode.entities;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "concerto")
public class Concerto extends Event {
    @Id
    @GeneratedValue
    private UUID concertId;
    @Enumerated(EnumType.STRING)
    private Genre genre;
    private Boolean isStreaming;

    public Concerto() {
    }

    public Concerto(Genre genre, Boolean isStreaming) {
        this.genre = genre;
        this.isStreaming = isStreaming;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Boolean getStreaming() {
        return isStreaming;
    }

    public void setStreaming(Boolean streaming) {
        isStreaming = streaming;
    }

    public UUID getConcertId() {
        return concertId;
    }

    @Override
    public String toString() {
        return "Concerto Details: {" +
                "concertId=" + concertId +
                ", genre=" + genre +
                ", isStreaming=" + isStreaming +
                '}';
    }
}
