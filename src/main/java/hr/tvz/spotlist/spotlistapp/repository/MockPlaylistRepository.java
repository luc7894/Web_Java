package hr.tvz.spotlist.spotlistapp.repository;

import hr.tvz.spotlist.spotlistapp.model.Playlist;
import hr.tvz.spotlist.spotlistapp.model.PlaylistCommand;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;


@Repository
public abstract class MockPlaylistRepository implements PlaylistRepository {


    private final List<Playlist> playlists = new ArrayList<>(Arrays.asList(
            new Playlist(1L, "D&b", "Electronic", "Drum and bass", "High energetic", true, LocalDateTime.now()),
            new Playlist(2L, "Workout", "High energy", "Rap", "Energetic", false, LocalDateTime.now())
    ));

    @Override
    public List<Playlist> findAll() {
        return playlists;
    }

    @Override
    public Optional<Playlist> findById(Long id) {
        return playlists.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    //sa labosa vjezba
    @Override
    public Optional<Playlist> findByTitle(String val) {
        return playlists.stream()
                .filter(p -> p.getTitle().equals(val))
                .findFirst();
    }

    @Override
    public Playlist add(Playlist playlist){
        playlists.add(playlist);
        return playlist;
    }

    @Override
    public List<Playlist> delete(Long id) {
        Playlist playlist= playlists.stream().filter(playlist1 -> playlist1.getId().equals(id)).findFirst().orElse(null);
        playlists.remove(playlist);

        return playlists;
    }
//za bean validcaciju
    @Override
    public boolean duplicateCheckByTitle(String title) {
        return playlists.stream()
                .anyMatch(p -> p.getTitle().equals(title));
    }

    @Override
    public boolean deleteByTitle(String title) {
        return playlists.removeIf(p -> p.getTitle().equals(title));
    }

    @Override
    public Optional<Playlist> findByGenre(String genre) {
        return playlists.stream()
                .filter(p -> p.getGenre().equals(genre))
                .findFirst();
    }

    //vjezba2lab

    @Override
    public Optional<Playlist> findByMood(String mood) {
        return playlists.stream()
                .filter(p -> p.getMood().equals(mood))
                .findFirst();
    }

    //update liste

    @Override
    public Optional<Playlist> update(Long id, PlaylistCommand command) {
        return playlists.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .map(p -> {
                    p.setTitle(command.getTitle());
                    p.setDescription(command.getDescription());
                    p.setGenre(command.getGenre());
                    p.setMood(command.getMood());
                    p.setIsPublic(command.getIsPublic());
                    return p;
                });
    }
}
