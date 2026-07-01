package hr.tvz.tourneyhub.tourneyhubapp.service;

import hr.tvz.tourneyhub.tourneyhubapp.dto.PlayerCommand;
import hr.tvz.tourneyhub.tourneyhubapp.dto.PlayerDTO;
import hr.tvz.tourneyhub.tourneyhubapp.model.Player;
import hr.tvz.tourneyhub.tourneyhubapp.repository.PlayerJpaRepository;
import hr.tvz.tourneyhub.tourneyhubapp.repository.TeamJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class PlayerServiceImpl implements PlayerService {

    private final PlayerJpaRepository playerJpaRepository;
    private final TeamJpaRepository teamJpaRepository;

    @Override
    public List<PlayerDTO> getAllPlayers() {
        return playerJpaRepository.findAll().stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public List<PlayerDTO> getPlayersByTeamId(Long teamId) {
        return playerJpaRepository.findByTeamId(teamId).stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public Optional<PlayerDTO> save(PlayerCommand command) {
        return teamJpaRepository.findById(command.getTeamId()).map(team -> {
            Player player = Player.builder()
                    .team(team)
                    .username(command.getUsername())
                    .role(command.getRole())
                    .country(command.getCountry())
                    .build();
            return mapToDTO(playerJpaRepository.save(player));
        });
    }

    private PlayerDTO mapToDTO(Player player) {
        return PlayerDTO.builder()
                .id(player.getId())
                .teamId(player.getTeam().getId())
                .username(player.getUsername())
                .role(player.getRole())
                .country(player.getCountry())
                .build();
    }
}
