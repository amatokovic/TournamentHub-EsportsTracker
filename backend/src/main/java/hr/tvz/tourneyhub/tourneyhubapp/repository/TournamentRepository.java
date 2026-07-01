package hr.tvz.tourneyhub.tourneyhubapp.repository;

import hr.tvz.tourneyhub.tourneyhubapp.model.Tournament;

import java.util.List;
import java.util.Optional;

public interface TournamentRepository {
    List<Tournament> findAll();
    Optional<Tournament> findById(Long id);
    Optional<Tournament> findByName(String val);
    List<Tournament> findByGame(String game);
    Tournament save(Tournament tournament);
    boolean deleteByName(String name);
    boolean existsByName(String name);
    boolean update(String oldName, Tournament tournament);
}
