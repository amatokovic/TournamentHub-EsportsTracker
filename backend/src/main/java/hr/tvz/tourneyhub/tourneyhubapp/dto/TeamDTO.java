package hr.tvz.tourneyhub.tourneyhubapp.dto;

import lombok.*;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class TeamDTO {
    private Long id;
    private Long tournamentId;
    private String name;
    private String tag;
    private Integer eloRating;
    private Integer wins;
    private Integer losses;
}
