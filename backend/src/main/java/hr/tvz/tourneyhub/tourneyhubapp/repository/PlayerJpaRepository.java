package hr.tvz.tourneyhub.tourneyhubapp.repository;

import hr.tvz.tourneyhub.tourneyhubapp.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlayerJpaRepository extends JpaRepository<Player, Long> {
    List<Player> findByTeamId(Long teamId);
}
