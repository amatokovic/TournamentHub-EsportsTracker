package hr.tvz.tourneyhub.tourneyhubapp.controller;

import hr.tvz.tourneyhub.tourneyhubapp.model.Tournament;
import hr.tvz.tourneyhub.tourneyhubapp.model.TournamentAnnouncement;
import hr.tvz.tourneyhub.tourneyhubapp.repository.AnnouncementRepository;
import hr.tvz.tourneyhub.tourneyhubapp.security.JwtAuthenticationFilter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AnnouncementController.class)
@AutoConfigureMockMvc(addFilters = false)
class AnnouncementControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AnnouncementRepository announcementRepository;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    private TournamentAnnouncement announcement() {
        Tournament tournament = Tournament.builder()
                .id(1L)
                .name("EU Masters Spring 2025")
                .game("League of Legends")
                .build();

        return TournamentAnnouncement.builder()
                .id(1L)
                .title("Raspored mečeva objavljen")
                .content("Pogledajte raspored na službenoj stranici.")
                .postedDate(LocalDate.of(2025, 3, 1))
                .tournament(tournament)
                .build();
    }

    @Test
    @WithMockUser
    void getAll_shouldReturnAnnouncements() throws Exception {
        when(announcementRepository.findAll())
                .thenReturn(List.of(announcement()));

        mockMvc.perform(get("/api/announcements"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Raspored mečeva objavljen"));
    }

    @Test
    @WithMockUser
    void getAll_whenEmpty_shouldReturnEmptyList() throws Exception {
        when(announcementRepository.findAll())
                .thenReturn(List.of());

        mockMvc.perform(get("/api/announcements"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    @WithMockUser
    void getByTournament_shouldReturnAnnouncements() throws Exception {
        when(announcementRepository.findByTournamentName("EU Masters Spring 2025"))
                .thenReturn(List.of(announcement()));

        mockMvc.perform(get("/api/announcements/tournament/EU Masters Spring 2025"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Raspored mečeva objavljen"));
    }
}
