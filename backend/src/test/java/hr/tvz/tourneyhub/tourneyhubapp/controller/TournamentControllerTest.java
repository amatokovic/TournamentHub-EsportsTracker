package hr.tvz.tourneyhub.tourneyhubapp.controller;

import hr.tvz.tourneyhub.tourneyhubapp.dto.TournamentCommand;
import hr.tvz.tourneyhub.tourneyhubapp.dto.TournamentDTO;
import hr.tvz.tourneyhub.tourneyhubapp.security.JwtAuthenticationFilter;
import hr.tvz.tourneyhub.tourneyhubapp.service.TournamentService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TournamentController.class)
@AutoConfigureMockMvc(addFilters = false)
class TournamentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TournamentService tournamentService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    private TournamentDTO tournament1() {
        return TournamentDTO.builder()
                .id(1L)
                .name("EU Masters Spring 2025")
                .game("League of Legends")
                .startDate(LocalDate.of(2025, 3, 10))
                .endDate(LocalDate.of(2025, 4, 20))
                .maxTeams(16)
                .currentTeams(2)
                .status("ONGOING")
                .build();
    }

    private TournamentDTO tournament2() {
        return TournamentDTO.builder()
                .id(2L)
                .name("Valorant Champions Tour 2025")
                .game("Valorant")
                .startDate(LocalDate.of(2025, 6, 1))
                .endDate(LocalDate.of(2025, 7, 15))
                .maxTeams(32)
                .currentTeams(1)
                .status("UPCOMING")
                .build();
    }

    @Test
    @WithMockUser
    @DisplayName("GET /api/tournaments vraća sve turnire")
    void getAllTournaments_returnsList() throws Exception {
        when(tournamentService.getAllTournaments())
                .thenReturn(List.of(tournament1(), tournament2()));

        mockMvc.perform(get("/api/tournaments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("EU Masters Spring 2025"))
                .andExpect(jsonPath("$[1].game").value("Valorant"));
    }

    @Test
    @WithMockUser
    @DisplayName("GET /api/tournaments vraća praznu listu")
    void getAllTournaments_empty_returnsEmptyList() throws Exception {
        when(tournamentService.getAllTournaments()).thenReturn(List.of());

        mockMvc.perform(get("/api/tournaments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    @WithMockUser
    @DisplayName("GET /api/tournaments/{id} vraća 200 ako postoji")
    void getTournamentById_existing_returnsOk() throws Exception {
        when(tournamentService.getTournamentById(1L))
                .thenReturn(Optional.of(tournament1()));

        mockMvc.perform(get("/api/tournaments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("EU Masters Spring 2025"));
    }

    @Test
    @WithMockUser
    @DisplayName("GET /api/tournaments/{id} vraća 404 ako ne postoji")
    void getTournamentById_missing_returnsNotFound() throws Exception {
        when(tournamentService.getTournamentById(99L))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/api/tournaments/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser
    @DisplayName("GET /api/tournaments/name/{name} vraća 200 ako postoji")
    void getTournamentByName_existing_returnsOk() throws Exception {
        when(tournamentService.getTournamentByName("EU Masters Spring 2025"))
                .thenReturn(Optional.of(tournament1()));

        mockMvc.perform(get("/api/tournaments/name/EU Masters Spring 2025"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("EU Masters Spring 2025"));
    }

    @Test
    @WithMockUser
    @DisplayName("GET /api/tournaments/name/{name} vraća 404 ako ne postoji")
    void getTournamentByName_missing_returnsNotFound() throws Exception {
        when(tournamentService.getTournamentByName("Nepostojeci"))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/api/tournaments/name/Nepostojeci"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser
    @DisplayName("GET /api/tournaments/search vraća rezultate")
    void getTournamentsByGame_returnsList() throws Exception {
        when(tournamentService.getTournamentsByGame("Valorant"))
                .thenReturn(List.of(tournament2()));

        mockMvc.perform(get("/api/tournaments/search")
                        .param("game", "Valorant"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].game").value("Valorant"));
    }

    @Test
    @WithMockUser
    @DisplayName("GET /api/tournaments/search vraća 404 ako nema rezultata")
    void getTournamentsByGame_empty_returnsNotFound() throws Exception {
        when(tournamentService.getTournamentsByGame("Minecraft"))
                .thenReturn(List.of());

        mockMvc.perform(get("/api/tournaments/search")
                        .param("game", "Minecraft"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser
    @DirtiesContext
    @DisplayName("POST /api/tournaments vraća 201 za valjani payload")
    void createTournament_validPayload_returnsCreated() throws Exception {
        TournamentDTO saved = TournamentDTO.builder()
                .id(10L)
                .name("New Tournament")
                .game("CS2")
                .startDate(LocalDate.of(2026, 5, 10))
                .maxTeams(16)
                .currentTeams(0)
                .status("UPCOMING")
                .build();

        when(tournamentService.save(any(TournamentCommand.class)))
                .thenReturn(Optional.of(saved));

        mockMvc.perform(post("/api/tournaments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "New Tournament",
                                  "game": "CS2",
                                  "startDate": "2026-05-10",
                                  "maxTeams": 16,
                                  "prizePool": 50000.0
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("New Tournament"))
                .andExpect(jsonPath("$.status").value("UPCOMING"));

        verify(tournamentService).save(any(TournamentCommand.class));
    }

    @Test
    @WithMockUser
    @DirtiesContext
    @DisplayName("POST /api/tournaments vraća 400 za nevalidan payload")
    void createTournament_invalidPayload_returnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/tournaments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "",
                                  "game": "",
                                  "startDate": null,
                                  "maxTeams": -5,
                                  "prizePool": -100.0
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser
    @DirtiesContext
    @DisplayName("POST /api/tournaments vraća 409 ako turnir već postoji")
    void createTournament_duplicate_returnsConflict() throws Exception {
        when(tournamentService.save(any(TournamentCommand.class)))
                .thenReturn(Optional.empty());

        mockMvc.perform(post("/api/tournaments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "EU Masters Spring 2025",
                                  "game": "League of Legends",
                                  "startDate": "2025-03-10",
                                  "maxTeams": 16,
                                  "prizePool": 50000.0
                                }
                                """))
                .andExpect(status().isConflict());
    }

    @Test
    @WithMockUser
    @DirtiesContext
    @DisplayName("PUT /api/tournaments/{name} vraća 200 ako postoji")
    void updateTournament_existing_returnsOk() throws Exception {
        TournamentDTO updated = TournamentDTO.builder()
                .id(1L)
                .name("Updated Tournament")
                .game("CS2")
                .startDate(LocalDate.of(2026, 6, 1))
                .maxTeams(32)
                .currentTeams(0)
                .status("UPCOMING")
                .build();

        when(tournamentService.update(any(String.class), any(TournamentCommand.class)))
                .thenReturn(Optional.of(updated));

        mockMvc.perform(put("/api/tournaments/EU Masters Spring 2025")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Updated Tournament",
                                  "game": "CS2",
                                  "startDate": "2026-06-01",
                                  "maxTeams": 32,
                                  "prizePool": 100000.0
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Tournament"))
                .andExpect(jsonPath("$.game").value("CS2"));
    }

    @Test
    @WithMockUser
    @DirtiesContext
    @DisplayName("PUT /api/tournaments/{name} vraća 404 ako ne postoji")
    void updateTournament_missing_returnsNotFound() throws Exception {
        when(tournamentService.update(any(String.class), any(TournamentCommand.class)))
                .thenReturn(Optional.empty());

        mockMvc.perform(put("/api/tournaments/Nepostojeci")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Updated Tournament",
                                  "game": "CS2",
                                  "startDate": "2026-06-01",
                                  "maxTeams": 32,
                                  "prizePool": 100000.0
                                }
                                """))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser
    @DirtiesContext
    @DisplayName("DELETE /api/tournaments/{name} vraća 204 ako je obrisano")
    void deleteTournament_existing_returnsNoContent() throws Exception {
        when(tournamentService.deleteByName("EU Masters Spring 2025"))
                .thenReturn(true);

        mockMvc.perform(delete("/api/tournaments/EU Masters Spring 2025"))
                .andExpect(status().isNoContent());

        verify(tournamentService).deleteByName("EU Masters Spring 2025");
    }

    @Test
    @WithMockUser
    @DirtiesContext
    @DisplayName("DELETE /api/tournaments/{name} vraća 404 ako ne postoji")
    void deleteTournament_missing_returnsNotFound() throws Exception {
        when(tournamentService.deleteByName("Nepostojeci"))
                .thenReturn(false);

        mockMvc.perform(delete("/api/tournaments/Nepostojeci"))
                .andExpect(status().isNotFound());
    }

    /*
    @Test
    @WithMockUser
    @DirtiesContext
    @DisplayName("POST /api/tournaments/teams vraća 201")
    void createTeamStub_returnsCreated() throws Exception {
        mockMvc.perform(post("/api/tournaments/teams")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Team Vitality",
                                  "tag": "VIT",
                                  "eloRating": 1450,
                                  "tournamentId": 1
                                }
                                """))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser
    @DirtiesContext
    @DisplayName("POST /api/tournaments/matches vraća 201")
    void createMatchStub_returnsCreated() throws Exception {
        mockMvc.perform(post("/api/tournaments/matches")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "tournamentId": 1,
                                  "team1Id": 1,
                                  "team2Id": 2,
                                  "scheduledAt": "2030-05-10T18:00:00"
                                }
                                """))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser
    @DirtiesContext
    @DisplayName("POST /api/tournaments/players vraća 201")
    void createPlayerStub_returnsCreated() throws Exception {
        mockMvc.perform(post("/api/tournaments/players")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "username": "s1mple",
                                  "role": "AWPer",
                                  "country": "Ukraine",
                                  "teamId": 1
                                }
                                """))
                .andExpect(status().isCreated());
    }
     */
}
