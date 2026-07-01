package hr.tvz.tourneyhub.tourneyhubapp.controller;

import hr.tvz.tourneyhub.tourneyhubapp.dto.*;
import hr.tvz.tourneyhub.tourneyhubapp.service.TournamentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tournaments")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class TournamentController {
    private final TournamentService tournamentService;

    @GetMapping
    public ResponseEntity<List<TournamentDTO>> getAllTournaments() {
        return ResponseEntity.ok(tournamentService.getAllTournaments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TournamentDTO> getTournamentById(@PathVariable Long id) {
        return tournamentService.getTournamentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<TournamentDTO> getTournamentByName(@PathVariable String name) {
        return tournamentService.getTournamentByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<List<TournamentDTO>> getTournamentsByGame(
            @RequestParam String game) {
        List<TournamentDTO> results = tournamentService.getTournamentsByGame(game);
        if (results.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(results);
    }

    @PostMapping
    public ResponseEntity<TournamentDTO> createTournament(
            @Valid @RequestBody TournamentCommand command) {
        return tournamentService.save(command)
                .map(dto -> ResponseEntity.status(HttpStatus.CREATED).body(dto))
                .orElse(ResponseEntity.status(HttpStatus.CONFLICT).build());
    }

    @PostMapping("/teams")
    public ResponseEntity<Void> createTeam(@Valid @RequestBody TeamCommand command) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/matches")
    public ResponseEntity<Void> createMatch(@Valid @RequestBody MatchCommand command) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/players")
    public ResponseEntity<Void> createPlayer(@Valid @RequestBody PlayerCommand command) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<Void> deleteTournament(@PathVariable String name) {
        boolean deleted = tournamentService.deleteByName(name);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{name}")
    public ResponseEntity<TournamentDTO> updateTournament(
            @PathVariable String name,
            @Valid @RequestBody TournamentCommand command) {
        return tournamentService.update(name, command)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
