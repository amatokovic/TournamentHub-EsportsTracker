package hr.tvz.tourneyhub.tourneyhubapp.controller;

import hr.tvz.tourneyhub.tourneyhubapp.dto.PlayerCommand;
import hr.tvz.tourneyhub.tourneyhubapp.dto.PlayerDTO;
import hr.tvz.tourneyhub.tourneyhubapp.security.JwtAuthenticationFilter;
import hr.tvz.tourneyhub.tourneyhubapp.service.PlayerService;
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
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PlayerController.class)
@AutoConfigureMockMvc(addFilters = false)
class PlayerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PlayerService playerService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    private PlayerDTO player1() {
        return PlayerDTO.builder()
                .id(1L)
                .teamId(1L)
                .username("s1mple")
                .role("AWPer")
                .country("Ukraine")
                .build();
    }

    @Test
    @WithMockUser
    void getAllPlayers_shouldReturnPlayers() throws Exception {
        when(playerService.getAllPlayers())
                .thenReturn(List.of(player1()));

        mockMvc.perform(get("/api/players"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].username").value("s1mple"));
    }

    @Test
    @WithMockUser
    void getPlayersByTeam_shouldReturnPlayers() throws Exception {
        when(playerService.getPlayersByTeamId(1L))
                .thenReturn(List.of(player1()));

        mockMvc.perform(get("/api/players/team/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].teamId").value(1));
    }

    @Test
    @WithMockUser
    @DirtiesContext
    void createPlayer_validPayload_shouldReturn201() throws Exception {
        when(playerService.save(any(PlayerCommand.class)))
                .thenReturn(Optional.of(player1()));

        mockMvc.perform(post("/api/players")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "username": "s1mple",
                                  "role": "AWPer",
                                  "country": "Ukraine",
                                  "teamId": 1
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username").value("s1mple"));
    }

    @Test
    @WithMockUser
    @DirtiesContext
    void createPlayer_invalidPayload_shouldReturn400() throws Exception {
        mockMvc.perform(post("/api/players")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "username": "",
                                  "role": "",
                                  "country": "",
                                  "teamId": -1
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser
    @DirtiesContext
    void createPlayer_whenTeamMissing_shouldReturn404() throws Exception {
        when(playerService.save(any(PlayerCommand.class)))
                .thenReturn(Optional.empty());

        mockMvc.perform(post("/api/players")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "username": "newplayer",
                                  "role": "Support",
                                  "country": "Croatia",
                                  "teamId": 99
                                }
                                """))
                .andExpect(status().isNotFound());
    }
}
