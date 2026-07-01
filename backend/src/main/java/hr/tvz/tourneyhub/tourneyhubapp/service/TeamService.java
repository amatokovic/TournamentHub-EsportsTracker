package hr.tvz.tourneyhub.tourneyhubapp.service;

import hr.tvz.tourneyhub.tourneyhubapp.dto.TeamCommand;
import hr.tvz.tourneyhub.tourneyhubapp.dto.TeamDTO;
import java.util.List;
import java.util.Optional;

public interface TeamService {
    List<TeamDTO> getAllTeams();
    Optional<TeamDTO> getTeamById(Long id);
    List<TeamDTO> getTeamsByTournamentId(Long tournamentId);
    Optional<TeamDTO> save(TeamCommand command);
    Optional<TeamDTO> update(Long id, TeamCommand command);
    boolean deleteById(Long id);
    void updateEloRatings();
    void printLastFiveTeams();
}
