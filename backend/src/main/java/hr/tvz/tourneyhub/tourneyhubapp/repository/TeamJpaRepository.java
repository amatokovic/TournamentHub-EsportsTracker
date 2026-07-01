package hr.tvz.tourneyhub.tourneyhubapp.repository;

import hr.tvz.tourneyhub.tourneyhubapp.model.Team;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@Primary
public interface TeamJpaRepository extends JpaRepository<Team, Long> {
    List<Team> findByTournamentId(Long tournamentId);
    List<Team> findTop5ByOrderByIdDesc();
}
