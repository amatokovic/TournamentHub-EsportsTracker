package hr.tvz.tourneyhub.tourneyhubapp.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerCommand {
    @NotBlank(message = "Username je obavezan!")
    @Size(min = 3, max = 50, message = "Username mora imati izmedu {min} i {max} znakova")
    @Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "Username smije sadrzavati samo slova, brojeve i _")
    private String username;

    @NotBlank(message = "Uloga igraca je obavezna!")
    private String role;

    @NotBlank(message = "Drzava je obavezna!")
    @Size(min = 2, max = 60, message = "Naziv drzave mora imati izmedu {min} i {max} znakova")
    private String country;

    @NotNull(message = "ID tima je obavezan!")
    @Positive(message = "ID tima mora biti pozitivan broj")
    private Long teamId;
}
