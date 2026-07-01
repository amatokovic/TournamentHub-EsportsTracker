package hr.tvz.tourneyhub.tourneyhubapp.service;

import hr.tvz.tourneyhub.tourneyhubapp.dto.PlayerCommand;
import hr.tvz.tourneyhub.tourneyhubapp.dto.PlayerDTO;

import java.util.List;
import java.util.Optional;

public interface PlayerService {
    List<PlayerDTO> getAllPlayers();
    List<PlayerDTO> getPlayersByTeamId(Long teamId);
    Optional<PlayerDTO> save(PlayerCommand command);
}
