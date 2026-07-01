package hr.tvz.tourneyhub.tourneyhubapp.controller;

import hr.tvz.tourneyhub.tourneyhubapp.dto.TeamCommand;
import hr.tvz.tourneyhub.tourneyhubapp.dto.TeamDTO;
import hr.tvz.tourneyhub.tourneyhubapp.security.JwtAuthenticationFilter;
import hr.tvz.tourneyhub.tourneyhubapp.service.TeamService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TeamController.class)
@AutoConfigureMockMvc(addFilters = false)
class TeamControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TeamService teamService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    private TeamDTO team1() {
        return TeamDTO.builder()
                .id(1L)
                .tournamentId(1L)
                .name("Team Vitality")
                .tag("VIT")
                .eloRating(1450)
                .wins(8)
                .losses(2)
                .build();
    }

    @Test
    @WithMockUser
    void getAllTeams_shouldReturnTeams() throws Exception {
        when(teamService.getAllTeams())
                .thenReturn(List.of(team1()));

        mockMvc.perform(get("/api/teams"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Team Vitality"));
    }

    @Test
    @WithMockUser
    void getTeamById_existing_shouldReturn200() throws Exception {
        when(teamService.getTeamById(1L))
                .thenReturn(Optional.of(team1()));

        mockMvc.perform(get("/api/teams/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Team Vitality"));
    }

    @Test
    @WithMockUser
    void getTeamById_missing_shouldReturn404() throws Exception {
        when(teamService.getTeamById(99L))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/api/teams/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser
    void getTeamsByTournament_shouldReturnTeams() throws Exception {
        when(teamService.getTeamsByTournamentId(1L))
                .thenReturn(List.of(team1()));

        mockMvc.perform(get("/api/teams/tournament/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].tournamentId").value(1));
    }

    @Test
    @WithMockUser
    @DirtiesContext
    void createTeam_validPayload_shouldReturn201() throws Exception {
        when(teamService.save(any(TeamCommand.class)))
                .thenReturn(Optional.of(team1()));

        mockMvc.perform(post("/api/teams")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Team Vitality",
                                  "tag": "VIT",
                                  "eloRating": 1450,
                                  "tournamentId": 1
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Team Vitality"));
    }

    @Test
    @WithMockUser
    @DirtiesContext
    void createTeam_invalidPayload_shouldReturn400() throws Exception {
        mockMvc.perform(post("/api/teams")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "",
                                  "tag": "",
                                  "eloRating": -1,
                                  "tournamentId": -1
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser
    @DirtiesContext
    void createTeam_conflict_shouldReturn409() throws Exception {
        when(teamService.save(any(TeamCommand.class)))
                .thenReturn(Optional.empty());

        mockMvc.perform(post("/api/teams")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Unknown",
                                  "tag": "UNK",
                                  "eloRating": 1000,
                                  "tournamentId": 99
                                }
                                """))
                .andExpect(status().isConflict());
    }

    @Test
    @WithMockUser
    @DirtiesContext
    void updateTeam_existing_shouldReturn200() throws Exception {
        when(teamService.update(anyLong(), any(TeamCommand.class)))
                .thenReturn(Optional.of(team1()));

        mockMvc.perform(put("/api/teams/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Team Vitality",
                                  "tag": "VIT",
                                  "eloRating": 1500,
                                  "tournamentId": 1
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Team Vitality"));
    }

    @Test
    @WithMockUser
    @DirtiesContext
    void updateTeam_missing_shouldReturn404() throws Exception {
        when(teamService.update(anyLong(), any(TeamCommand.class)))
                .thenReturn(Optional.empty());

        mockMvc.perform(put("/api/teams/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Missing Team",
                                  "tag": "MIS",
                                  "eloRating": 1000,
                                  "tournamentId": 1
                                }
                                """))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser
    @DirtiesContext
    void deleteTeam_existing_shouldReturn204() throws Exception {
        when(teamService.deleteById(1L))
                .thenReturn(true);

        mockMvc.perform(delete("/api/teams/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser
    @DirtiesContext
    void deleteTeam_missing_shouldReturn404() throws Exception {
        when(teamService.deleteById(99L))
                .thenReturn(false);

        mockMvc.perform(delete("/api/teams/99"))
                .andExpect(status().isNotFound());
    }
}
