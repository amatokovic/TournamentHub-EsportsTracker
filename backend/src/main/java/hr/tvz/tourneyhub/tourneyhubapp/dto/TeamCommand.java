package hr.tvz.tourneyhub.tourneyhubapp.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeamCommand {
    @NotBlank(message = "Naziv tima je obavezan!")
    @Size(min = 2, max = 100, message = "Naziv mora imati izmedu {min} i {max} znakova")
    private String name;

    @NotBlank(message = "Tag tima je obavezan!")
    @Size(min = 2, max = 10, message = "Tag mora imati izmedu {min} i {max} znakova")
    private String tag;

    @NotNull(message = "ELO rating ne moze biti negativan")
    @PositiveOrZero(message = "ELO rating ne može biti negativan")
    private Integer eloRating;

    @NotNull(message = "ID turnira je obavezan!")
    @Positive(message = "ID turnira mora biti pozitivan broj")
    private Long tournamentId;
}
