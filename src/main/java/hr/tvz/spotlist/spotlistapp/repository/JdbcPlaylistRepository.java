package hr.tvz.spotlist.spotlistapp.repository;

import hr.tvz.spotlist.spotlistapp.model.Playlist;
import hr.tvz.spotlist.spotlistapp.model.PlaylistCommand;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Primary
@Repository
public class JdbcPlaylistRepository implements PlaylistRepository {

    private final JdbcTemplate jdbcTemplate;
    private final SimpleJdbcInsert simpleJdbcInsert;

    public JdbcPlaylistRepository(JdbcTemplate jdbcTemplate, DataSource dataSource) {
        this.jdbcTemplate = jdbcTemplate;
        this.simpleJdbcInsert = new SimpleJdbcInsert(dataSource)
                .withTableName("playlist")
                .usingGeneratedKeyColumns("id");
    }

    private final RowMapper<Playlist> playlistRowMapper = (rs, rowNum) ->
            new Playlist(
                    rs.getLong("id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getString("genre"),
                    rs.getString("mood"),
                    rs.getBoolean("is_public"),
                    rs.getTimestamp("created_at").toLocalDateTime()
            );

    @Override
    public List<Playlist> findAll() {
        return jdbcTemplate.query("SELECT * FROM playlist", playlistRowMapper);
    }

    @Override
    public Optional<Playlist> findById(Long id) {
        return jdbcTemplate.query(
                        "SELECT * FROM playlist WHERE id = ?",
                        playlistRowMapper, id)
                .stream().findFirst();
    }

    @Override
    public Optional<Playlist> findByTitle(String title) {
        return jdbcTemplate.query(
                        "SELECT * FROM playlist WHERE title = ?",
                        playlistRowMapper, title)
                .stream().findFirst();
    }

    @Override
    public Optional<Playlist> findByGenre(String genre) {
        return jdbcTemplate.query(
                        "SELECT * FROM playlist WHERE genre = ?",
                        playlistRowMapper, genre)
                .stream().findFirst();
    }

    @Override
    public Playlist add(Playlist playlist) {
        Map<String, Object> params = new HashMap<>();
        params.put("title", playlist.getTitle());
        params.put("description", playlist.getDescription());
        params.put("genre", playlist.getGenre());
        params.put("mood", playlist.getMood());
        params.put("is_public", playlist.getIsPublic());
        params.put("created_at", LocalDateTime.now());

        Number id = simpleJdbcInsert.executeAndReturnKey(params);
        playlist.setId(id.longValue());
        return playlist;
    }

    @Override
    public boolean duplicateCheckByTitle(String title) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM playlist WHERE title = ?",
                Integer.class, title);
        return count != null && count > 0;
    }

    @Override
    public Optional<Playlist> update(Long id, PlaylistCommand command) {
        int rows = jdbcTemplate.update(
                "UPDATE playlist SET title=?, description=?, genre=?, mood=?, is_public=? WHERE id=?",
                command.getTitle(),
                command.getDescription(),
                command.getGenre(),
                command.getMood(),
                command.getIsPublic(),
                id
        );

        if (rows > 0) {
            return findById(id);
        }

        return Optional.empty();
    }

    @Override
    public List<Playlist> delete(Long id) {
        jdbcTemplate.update("DELETE FROM playlist WHERE id = ?", id);
        return findAll();
    }

    @Override
    public Optional<Playlist> findByMood(String mood) {
        return jdbcTemplate.query(
                        "SELECT * FROM playlist WHERE mood = ?",
                        playlistRowMapper, mood)
                .stream().findFirst();
    }

    @Override
    public boolean deleteByTitle(String title) {
        int rows = jdbcTemplate.update(
                "DELETE FROM playlist WHERE title = ?", title);
        return rows > 0;
    }

    @Override
    public Playlist addPrivacy(String title, Boolean isPublic) {
        jdbcTemplate.update(
                "INSERT INTO playlist (title, is_public, created_at) VALUES (?, ?, ?)",
                title,
                isPublic,
                LocalDateTime.now()
        );
        return findByTitle(title).orElseThrow();
    }

    @Override
    public Optional<Playlist> updateByTitle(String title, PlaylistCommand command) {
        int rows = jdbcTemplate.update(
                "UPDATE playlist SET title=?, description=?, genre=?, mood=?, is_public=? WHERE title=?",
                command.getTitle(),
                command.getDescription(),
                command.getGenre(),
                command.getMood(),
                command.getIsPublic(),
                title
        );

        if (rows > 0) {

            return findByTitle(command.getTitle());
        }

        return Optional.empty();
    }
}