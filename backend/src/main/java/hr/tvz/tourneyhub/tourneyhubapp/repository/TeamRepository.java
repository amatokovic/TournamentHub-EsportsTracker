package hr.tvz.tourneyhub.tourneyhubapp.repository;

import hr.tvz.tourneyhub.tourneyhubapp.model.Team;
import java.util.List;
import java.util.Optional;

public interface TeamRepository {
    List<Team> findAll();
    Optional<Team> findById(Long id);
    List<Team> findByTournamentId(Long tournamentId);
    Team save(Team team);
    boolean update(Long id, Team team);
    boolean deleteById(Long id);
}
