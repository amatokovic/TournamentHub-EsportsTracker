package hr.tvz.tourneyhub.tourneyhubapp.repository;

import hr.tvz.tourneyhub.tourneyhubapp.model.Team;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
/*
@Repository
@Primary
public class JdbcTeamRepository implements TeamRepository {
    private final JdbcTemplate jdbcTemplate;
    private final SimpleJdbcInsert jdbcInsert;

    private static final RowMapper<Team> TEAM_MAPPER = (rs, rowNum) ->
            Team.builder()
                    .id(rs.getLong("id"))
                    .tournamentId(rs.getLong("tournament_id"))
                    .name(rs.getString("name"))
                    .tag(rs.getString("tag"))
                    .eloRating(rs.getObject("elo_rating") != null ? rs.getInt("elo_rating") : null)
                    .wins(rs.getObject("wins") != null ? rs.getInt("wins") : null)
                    .losses(rs.getObject("losses") != null ? rs.getInt("losses") : null)
                    .build();

    public JdbcTeamRepository(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.jdbcInsert = new SimpleJdbcInsert(dataSource)
                .withTableName("team")
                .usingGeneratedKeyColumns("id");
    }

    @Override
    public List<Team> findAll() {
        return jdbcTemplate.query("SELECT * FROM team ORDER BY name", TEAM_MAPPER);
    }

    @Override
    public Optional<Team> findById(Long id) {
        List<Team> results = jdbcTemplate.query(
                "SELECT * FROM team WHERE id = ?", TEAM_MAPPER, id);
        return results.stream().findFirst();
    }

    @Override
    public List<Team> findByTournamentId(Long tournamentId) {
        return jdbcTemplate.query(
                "SELECT * FROM team WHERE tournament_id = ?", TEAM_MAPPER, tournamentId);
    }

    @Override
    public Team save(Team team) {
        Map<String, Object> params = new HashMap<>();
        params.put("tournament_id", team.getTournamentId());
        params.put("name", team.getName());
        params.put("tag", team.getTag());
        params.put("elo_rating", team.getEloRating());
        params.put("wins", team.getWins() != null ? team.getWins() : 0);
        params.put("losses", team.getLosses() != null ? team.getLosses() : 0);
        Number generatedId = jdbcInsert.executeAndReturnKey(params);
        team.setId(generatedId.longValue());
        return team;
    }

    @Override
    public boolean update(Long id, Team team) {
        int rowsAffected = jdbcTemplate.update(
                "UPDATE team SET name = ?, tag = ?, elo_rating = ?, " +
                        "wins = ?, losses = ?, tournament_id = ? WHERE id = ?",
                team.getName(),
                team.getTag(),
                team.getEloRating(),
                team.getWins(),
                team.getLosses(),
                team.getTournamentId(),
                id
        );
        return rowsAffected > 0;
    }

    @Override
    public boolean deleteById(Long id) {
        int rowsAffected = jdbcTemplate.update(
                "DELETE FROM team WHERE id = ?", id);
        return rowsAffected > 0;
    }
}
*/