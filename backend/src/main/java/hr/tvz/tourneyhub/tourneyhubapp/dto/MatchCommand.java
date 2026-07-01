package hr.tvz.tourneyhub.tourneyhubapp.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class MatchCommand {
    @NotNull(message = "ID turnir je obavezan!")
    @Positive(message = "ID turnira mora biti pozitivan broj")
    private Long tournamentId;

    @NotNull(message = "ID prvog tima je obavezan!")
    @Positive(message = "ID tima mora biti pozitivan broj")
    private Long team1Id;

    @NotNull(message = "ID drugog tima je obavezan!")
    @Positive(message = "ID tima mora biti pozitivan broj")
    private Long team2Id;

    @NotNull(message = "Datum i vrijeme meca su obavezni!")
    @Future(message = "Mec mora biti zakazan u budućnosti!")
    private LocalDateTime scheduledAt;
}
