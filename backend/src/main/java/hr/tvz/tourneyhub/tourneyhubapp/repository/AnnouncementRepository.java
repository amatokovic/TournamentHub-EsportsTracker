package hr.tvz.tourneyhub.tourneyhubapp.repository;

import hr.tvz.tourneyhub.tourneyhubapp.model.TournamentAnnouncement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AnnouncementRepository extends JpaRepository<TournamentAnnouncement, Long> {
    @Query("SELECT a FROM TournamentAnnouncement a WHERE a.tournament.name = :tournamentName ORDER BY a.postedDate DESC")
    List<TournamentAnnouncement> findByTournamentName(@Param("tournamentName") String tournamentName);
}
