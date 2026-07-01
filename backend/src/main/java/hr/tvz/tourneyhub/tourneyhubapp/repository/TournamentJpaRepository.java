package hr.tvz.tourneyhub.tourneyhubapp.repository;

import hr.tvz.tourneyhub.tourneyhubapp.model.Tournament;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

@Primary
public interface TournamentJpaRepository extends JpaRepository<Tournament, Long> {
    Optional<Tournament> findByNameIgnoreCase(String name);
    List<Tournament> findByGameIgnoreCase(String game);
    boolean existsByNameIgnoreCase(String name);
}
