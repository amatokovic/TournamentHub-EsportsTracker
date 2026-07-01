package hr.tvz.tourneyhub.tourneyhubapp.repository;

import hr.tvz.tourneyhub.tourneyhubapp.model.Tournament;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class MockTournamentRepository implements TournamentRepository {
    private final List<Tournament> tournaments;
    private Long idCounter = 4L;

    public MockTournamentRepository() {
        this.tournaments = new ArrayList<>();

        tournaments.add(Tournament.builder()
                .id(1L)
                .name("EU Masters Spring 2025")
                .game("League of Legends")
                .startDate(LocalDate.of(2025, 3, 10))
                .endDate(LocalDate.of(2025, 4, 20))
                .prizePool(50000.0)
                .maxTeams(16)
                .status("ONGOING")
                .build());

        tournaments.add(Tournament.builder()
                .id(2L)
                .name("Valorant Champions Tour 2025")
                .game("Valorant")
                .startDate(LocalDate.of(2025, 6, 1))
                .endDate(LocalDate.of(2025, 7, 15))
                .prizePool(200000.0)
                .maxTeams(32)
                .status("UPCOMING")
                .build());

        tournaments.add(Tournament.builder()
                .id(3L)
                .name("CS2 Major Prague")
                .game("Counter-Strike 2")
                .startDate(LocalDate.of(2025, 1, 5))
                .endDate(LocalDate.of(2025, 1, 25))
                .prizePool(1250000.0)
                .maxTeams(24)
                .status("FINISHED")
                .build());
    }

    @Override
    public List<Tournament> findAll() {
        return tournaments;
    }

    @Override
    public Optional<Tournament> findById(Long id) {
        return tournaments.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
    }

    @Override
    public Optional<Tournament> findByName(String val) {
        return tournaments.stream()
                .filter(t -> t.getName().equalsIgnoreCase(val))
                .findFirst();
    }

    @Override
    public List<Tournament> findByGame(String game) {
        return tournaments.stream()
                .filter(t -> t.getGame().equalsIgnoreCase(game))
                .toList();
    }

    @Override
    public Tournament save(Tournament tournament) {
        tournament.setId(idCounter++);
        tournaments.add(tournament);
        return tournament;
    }

    @Override
    public boolean deleteByName(String name) {
        return tournaments.removeIf(t -> t.getName().equalsIgnoreCase(name));
    }

    @Override
    public boolean existsByName(String name) {
        return tournaments.stream()
                .anyMatch(t -> t.getName().equalsIgnoreCase(name));
    }

    @Override
    public boolean update(String oldName, Tournament tournament) {
        return false;
    }
}
