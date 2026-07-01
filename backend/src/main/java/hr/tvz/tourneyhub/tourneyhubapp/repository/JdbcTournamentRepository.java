package hr.tvz.tourneyhub.tourneyhubapp.repository;

import hr.tvz.tourneyhub.tourneyhubapp.model.Tournament;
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

@Repository
@Primary
public class JdbcTournamentRepository implements TournamentRepository {

    private final JdbcTemplate jdbcTemplate;
    private final SimpleJdbcInsert jdbcInsert;

    private static final RowMapper<Tournament> TOURNAMENT_MAPPER = (rs, rowNum) ->
            Tournament.builder()
                    .id(rs.getLong("id"))
                    .name(rs.getString("name"))
                    .game(rs.getString("game"))
                    .startDate(rs.getDate("start_date") != null
                            ? rs.getDate("start_date").toLocalDate() : null)
                    .endDate(rs.getDate("end_date") != null
                            ? rs.getDate("end_date").toLocalDate() : null)
                    .prizePool(rs.getObject("prize_pool") != null
                            ? rs.getDouble("prize_pool") : null)
                    .maxTeams(rs.getObject("max_teams") != null
                            ? rs.getInt("max_teams") : null)
                    .status(rs.getString("status"))
                    .build();

    public JdbcTournamentRepository(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.jdbcInsert = new SimpleJdbcInsert(dataSource)
                .withTableName("tournament")
                .usingGeneratedKeyColumns("id");
    }

    @Override
    public List<Tournament> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM tournament ORDER BY name",
                TOURNAMENT_MAPPER
        );
    }

    @Override
    public Optional<Tournament> findById(Long id) {
        List<Tournament> results = jdbcTemplate.query(
                "SELECT * FROM tournament WHERE id = ?",
                TOURNAMENT_MAPPER,
                id
        );
        return results.stream().findFirst();
    }

    @Override
    public Optional<Tournament> findByName(String name) {
        List<Tournament> results = jdbcTemplate.query(
                "SELECT * FROM tournament WHERE LOWER(name) = LOWER(?)",
                TOURNAMENT_MAPPER,
                name
        );
        return results.stream().findFirst();
    }

    @Override
    public List<Tournament> findByGame(String game) {
        return jdbcTemplate.query(
                "SELECT * FROM tournament WHERE LOWER(game) = LOWER(?)",
                TOURNAMENT_MAPPER,
                game
        );
    }

    @Override
    public Tournament save(Tournament tournament) {
        Map<String, Object> params = new HashMap<>();
        params.put("name", tournament.getName());
        params.put("game", tournament.getGame());
        params.put("start_date", tournament.getStartDate());
        params.put("end_date", tournament.getEndDate());
        params.put("prize_pool", tournament.getPrizePool());
        params.put("max_teams", tournament.getMaxTeams());
        params.put("status", tournament.getStatus());

        Number generatedId = jdbcInsert.executeAndReturnKey(params);
        tournament.setId(generatedId.longValue());
        return tournament;
    }

    @Override
    public boolean deleteByName(String name) {
        int rowsAffected = jdbcTemplate.update(
                "DELETE FROM tournament WHERE LOWER(name) = LOWER(?)",
                name
        );
        return rowsAffected > 0;
    }

    @Override
    public boolean existsByName(String name) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM tournament WHERE LOWER(name) = LOWER(?)",
                Integer.class,
                name
        );
        return count != null && count > 0;
    }

    @Override
    public boolean update(String oldName, Tournament tournament) {
        int rowsAffected = jdbcTemplate.update(
                "UPDATE tournament SET name = ?, game = ?, start_date = ?, end_date = ?, " +
                        "prize_pool = ?, max_teams = ?, status = ? WHERE LOWER(name) = LOWER(?)",
                tournament.getName(),
                tournament.getGame(),
                tournament.getStartDate(),
                tournament.getEndDate(),
                tournament.getPrizePool(),
                tournament.getMaxTeams(),
                tournament.getStatus(),
                oldName
        );

        return rowsAffected > 0;
    }
}
