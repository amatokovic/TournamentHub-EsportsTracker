package hr.tvz.tourneyhub.tourneyhubapp.service;

import hr.tvz.tourneyhub.tourneyhubapp.dto.TournamentCommand;
import hr.tvz.tourneyhub.tourneyhubapp.dto.TournamentDTO;

import java.util.List;
import java.util.Optional;

public interface TournamentService {
    List<TournamentDTO> getAllTournaments();
    Optional<TournamentDTO> getTournamentById(Long id);
    Optional<TournamentDTO> getTournamentByName(String name);
    List<TournamentDTO> getTournamentsByGame(String game);
    Optional<TournamentDTO> save(TournamentCommand command);
    boolean deleteByName(String name);
    Optional<TournamentDTO> update(String name, TournamentCommand command);
}
