package hr.tvz.tourneyhub.tourneyhubapp.service;

import hr.tvz.tourneyhub.tourneyhubapp.dto.TournamentCommand;
import hr.tvz.tourneyhub.tourneyhubapp.dto.TournamentDTO;
import hr.tvz.tourneyhub.tourneyhubapp.model.Tournament;
import hr.tvz.tourneyhub.tourneyhubapp.repository.TournamentJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class TournamentServiceImpl implements TournamentService {

    private final TournamentJpaRepository tournamentJpaRepository;

    @Override
    public List<TournamentDTO> getAllTournaments() {
        return tournamentJpaRepository.findAll().
                stream()
                .map(this::mapToDTO).
                toList();
    }

    @Override
    public Optional<TournamentDTO> getTournamentById(Long id) {
        return tournamentJpaRepository.findById(id)
                .map(this::mapToDTO);
    }

    @Override
    public Optional<TournamentDTO> getTournamentByName(String name) {
        return tournamentJpaRepository.findByNameIgnoreCase(name).map(this::mapToDTO);
    }

    @Override
    public List<TournamentDTO> getTournamentsByGame(String game) {
        return tournamentJpaRepository.findByGameIgnoreCase(game).stream()
                .map(this::mapToDTO).toList();
    }

    @Override
    public Optional<TournamentDTO> save(TournamentCommand command) {
        if (tournamentJpaRepository.existsByNameIgnoreCase(command.getName())) {
            return Optional.empty();
        }
        Tournament tournament = Tournament.builder()
                .name(command.getName())
                .game(command.getGame())
                .startDate(command.getStartDate())
                .prizePool(command.getPrizePool())
                .maxTeams(command.getMaxTeams())
                .status("UPCOMING")
                .build();
        return Optional.of(mapToDTO(tournamentJpaRepository.save(tournament)));
    }

    @Override
    public boolean deleteByName(String name) {
        return tournamentJpaRepository.findByNameIgnoreCase(name).map(t -> {
            tournamentJpaRepository.delete(t);
            return true;
        }).orElse(false);
    }

    @Override
    public Optional<TournamentDTO> update(String name, TournamentCommand command) {
        return tournamentJpaRepository.findByNameIgnoreCase(name).map(existing -> {
            existing.setName(command.getName());
            existing.setGame(command.getGame());
            existing.setStartDate(command.getStartDate());
            existing.setPrizePool(command.getPrizePool());
            existing.setMaxTeams(command.getMaxTeams());
            return mapToDTO(tournamentJpaRepository.save(existing));
        });
    }

    private TournamentDTO mapToDTO(Tournament t) {
        return TournamentDTO.builder()
                .id(t.getId())
                .name(t.getName())
                .game(t.getGame())
                .startDate(t.getStartDate())
                .endDate(t.getEndDate())
                .maxTeams(t.getMaxTeams())
                .currentTeams(t.getTeams() != null ? t.getTeams().size() : 0)
                .status(t.getStatus())
                .build();
    }
}
