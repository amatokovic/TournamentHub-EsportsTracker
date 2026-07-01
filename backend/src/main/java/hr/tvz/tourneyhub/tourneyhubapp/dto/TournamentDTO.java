package hr.tvz.tourneyhub.tourneyhubapp.dto;

import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class TournamentDTO {
    private Long id;
    private String name;
    private String game;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer maxTeams;
    private Integer currentTeams;
    private String status;
}
