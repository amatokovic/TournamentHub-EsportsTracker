package hr.tvz.tourneyhub.tourneyhubapp.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TournamentCommand {
    @NotBlank(message = "Naziv turnira je obavezan!")
    private String name;

    @NotBlank(message = "Naziv igre je obavezan!")
    @Pattern(
            regexp = "^[A-Za-z0-9 :'-]{2,80}$",
            message = "Naziv igre smije sadržavati samo slova, brojeve i osnovne znakove"
    )
    private String game;

    @NotNull(message = "Datum početka je obavezan!")
    private LocalDate startDate;

    @Positive(message = "Broj timova mora biti pozitivan broj")
    @Max(value = 64, message = "Maksimalan broj timova je {value}")
    private Integer maxTeams;

    @PositiveOrZero(message = "Nagradni fond ne može biti negativan")
    private Double prizePool;
}
