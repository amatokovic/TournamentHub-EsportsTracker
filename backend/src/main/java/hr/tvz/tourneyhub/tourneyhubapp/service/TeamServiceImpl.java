package hr.tvz.tourneyhub.tourneyhubapp.service;

import hr.tvz.tourneyhub.tourneyhubapp.dto.TeamCommand;
import hr.tvz.tourneyhub.tourneyhubapp.dto.TeamDTO;
import hr.tvz.tourneyhub.tourneyhubapp.model.Team;
import hr.tvz.tourneyhub.tourneyhubapp.repository.TeamJpaRepository;
import hr.tvz.tourneyhub.tourneyhubapp.repository.TournamentJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class TeamServiceImpl implements TeamService {

    private final TeamJpaRepository teamJpaRepository;
    private final TournamentJpaRepository tournamentJpaRepository;

    @Override
    public List<TeamDTO> getAllTeams() {
        return teamJpaRepository.findAll().stream().map(this::mapToDTO).toList();
    }

    @Override
    public Optional<TeamDTO> getTeamById(Long id) {
        return teamJpaRepository.findById(id).map(this::mapToDTO);
    }

    @Override
    public List<TeamDTO> getTeamsByTournamentId(Long tournamentId) {
        return teamJpaRepository.findByTournamentId(tournamentId).stream()
                .map(this::mapToDTO).toList();
    }

    @Override
    public Optional<TeamDTO> save(TeamCommand command) {
        return tournamentJpaRepository.findById(command.getTournamentId()).map(tournament -> {
            Team team = Team.builder()
                    .tournament(tournament)
                    .name(command.getName())
                    .tag(command.getTag())
                    .eloRating(command.getEloRating())
                    .wins(0)
                    .losses(0)
                    .build();
            return mapToDTO(teamJpaRepository.save(team));
        });
    }

    @Override
    public Optional<TeamDTO> update(Long id, TeamCommand command) {
        return teamJpaRepository.findById(id).flatMap(existing ->
                tournamentJpaRepository.findById(command.getTournamentId()).map(tournament -> {
                    existing.setTournament(tournament);
                    existing.setName(command.getName());
                    existing.setTag(command.getTag());
                    existing.setEloRating(command.getEloRating());
                    return mapToDTO(teamJpaRepository.save(existing));
                })
        );
    }

    @Override
    public boolean deleteById(Long id) {
        if (teamJpaRepository.existsById(id)) {
            teamJpaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private TeamDTO mapToDTO(Team team) {
        return TeamDTO.builder()
                .id(team.getId())
                .tournamentId(team.getTournament().getId())
                .name(team.getName())
                .tag(team.getTag())
                .eloRating(team.getEloRating())
                .wins(team.getWins())
                .losses(team.getLosses())
                .build();
    }

    @Override
    public void updateEloRatings() {
        List<Team> teams = teamJpaRepository.findAll();

        for (Team team : teams) {
            int wins = team.getWins() != null ? team.getWins() : 0;
            int losses = team.getLosses() != null ? team.getLosses() : 0;
            int currentElo = team.getEloRating() != null ? team.getEloRating() : 1000;

            int newElo = 1000 + (wins * 25) - (losses * 15);

            if (newElo < 0) {
                newElo = 0;
            }

            team.setEloRating(newElo);
            teamJpaRepository.save(team);
        }
    }

    @Override
    public void printLastFiveTeams() {
        List<Team> teams = teamJpaRepository.findTop5ByOrderByIdDesc();

        if (teams.isEmpty()) {
            System.out.println("Nema zapisa u tablici team.");
            return;
        }

        System.out.println("Zadnjih 5 zapisa iz tablice team:");

        for (Team team : teams) {
            System.out.println(
                    "ID: " + team.getId() +
                            ", naziv: " + team.getName() +
                            ", tag: " + team.getTag() +
                            ", ELO: " + team.getEloRating()
            );
        }
    }
}
