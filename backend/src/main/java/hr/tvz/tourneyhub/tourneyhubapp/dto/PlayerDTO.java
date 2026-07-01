package hr.tvz.tourneyhub.tourneyhubapp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class PlayerDTO {
    private Long id;
    private Long teamId;
    private String username;
    private String role;
    private String country;
}
