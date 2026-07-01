package hr.tvz.tourneyhub.tourneyhubapp.jobs;

import hr.tvz.tourneyhub.tourneyhubapp.model.Match;
import hr.tvz.tourneyhub.tourneyhubapp.repository.MatchJpaRepository;
import hr.tvz.tourneyhub.tourneyhubapp.service.TeamService;
import lombok.extern.slf4j.Slf4j;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Component
public class TournamentMatchReminderJob implements Job {

    @Autowired
    private MatchJpaRepository matchJpaRepository;

    @Autowired
    private TeamService teamService;

    @Override
    public void execute(JobExecutionContext context) {
        String taskType = context.getMergedJobDataMap().getString("taskType");

        if ("REMINDER".equals(taskType)) {
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime next30Minutes = now.plusMinutes(30);

            List<Match> matches = matchJpaRepository.findByScheduledAtBetween(now, next30Minutes);

            if (matches.isEmpty()) {
                log.info("Nema mečeva u sljedećih 30 minuta.");
            } else {
                for (Match match : matches) {
                    log.info(
                            "Podsjetnik: meč ID {} počinje u {}. Tim {} protiv tima {}.",
                            match.getId(),
                            match.getScheduledAt(),
                            match.getTeam1Id(),
                            match.getTeam2Id()
                    );
                }
            }
        }

        if ("ELO_UPDATE".equals(taskType)) {
            teamService.updateEloRatings();
            log.info("ELO bodovi timova su ažurirani.");
        }

        if ("LAST_5_TEAMS".equals(taskType)) {
            teamService.printLastFiveTeams();
        }
    }
}
