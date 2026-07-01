package hr.tvz.tourneyhub.tourneyhubapp.controller;

import hr.tvz.tourneyhub.tourneyhubapp.model.TournamentAnnouncement;
import hr.tvz.tourneyhub.tourneyhubapp.repository.AnnouncementRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/announcements")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AnnouncementController {
    private final AnnouncementRepository announcementRepository;

    @GetMapping
    public ResponseEntity<List<TournamentAnnouncement>> getAll() {
        return ResponseEntity.ok(announcementRepository.findAll());
    }

    @GetMapping("/tournament/{name}")
    public ResponseEntity<List<TournamentAnnouncement>> getByTournament(
            @PathVariable String name) {
        return ResponseEntity.ok(
                announcementRepository.findByTournamentName(name));
    }
}
