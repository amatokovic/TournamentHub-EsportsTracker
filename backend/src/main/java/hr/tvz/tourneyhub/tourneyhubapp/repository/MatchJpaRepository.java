package hr.tvz.tourneyhub.tourneyhubapp.repository;

import hr.tvz.tourneyhub.tourneyhubapp.model.Match;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface MatchJpaRepository extends JpaRepository<Match, Long> {
    List<Match> findByScheduledAtBetween(LocalDateTime from, LocalDateTime to);
}
