package hr.tvz.tourneyhub.tourneyhubapp.config;

import hr.tvz.tourneyhub.tourneyhubapp.jobs.TournamentMatchReminderJob;
import org.quartz.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QuartzConfig {

    @Bean
    public JobDetail tournamentMatchReminderJobDetail() {
        return JobBuilder.newJob(TournamentMatchReminderJob.class)
                .withIdentity("tournamentmatchreminderjob")
                .storeDurably()
                .build();
    }

    @Bean
    public Trigger dailyMatchReminderTrigger(JobDetail tournamentMatchReminderJobDetail) {
        return TriggerBuilder.newTrigger()
                .forJob(tournamentMatchReminderJobDetail)
                .withIdentity("dailyMatchReminderTrigger")
                .usingJobData("taskType", "REMINDER")
                .withSchedule(CronScheduleBuilder.cronSchedule("0 0 8 * * ?"))
                .build();
    }

    @Bean
    public Trigger midnightEloUpdateTrigger(JobDetail tournamentMatchReminderJobDetail) {
        return TriggerBuilder.newTrigger()
                .forJob(tournamentMatchReminderJobDetail)
                .withIdentity("midnightEloUpdateTrigger")
                .usingJobData("taskType", "ELO_UPDATE")
                .withSchedule(CronScheduleBuilder.cronSchedule("0 0 0 * * ?"))
                .build();
    }

    @Bean
    public Trigger testReminderTrigger(JobDetail tournamentMatchReminderJobDetail) {
        return TriggerBuilder.newTrigger()
                .forJob(tournamentMatchReminderJobDetail)
                .withIdentity("testReminderTrigger")
                .usingJobData("taskType", "REMINDER")
                .withSchedule(CronScheduleBuilder.cronSchedule("0/30 * * * * ?"))
                .build();
    }


    @Bean
    public Trigger lastFiveTeamsTrigger(JobDetail tournamentMatchReminderJobDetail) {
        return TriggerBuilder.newTrigger()
                .forJob(tournamentMatchReminderJobDetail)
                .withIdentity("lastFiveTeamsTrigger")
                .usingJobData("taskType", "LAST_5_TEAMS")
                .withSchedule(CronScheduleBuilder.cronSchedule("0/10 * 15-21 ? * MON-FRI 2026"))
                .build();
    }
}
