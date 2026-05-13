package hr.tvz.spotlist.spotlistapp.repository;

import hr.tvz.spotlist.spotlistapp.model.Playlist;

import java.util.List;
import java.util.Optional;

public interface PlaylistRepository {

    List<Playlist> findAll();
    Optional<Playlist> findById(Long id);
    Optional<Playlist> findByTitle(String val);
    Playlist add(Playlist playlist);
    List<Playlist> delete(Long id);

    boolean duplicateCheckByTitle(String title);
    boolean deleteByTitle(String title);

    Optional<Playlist> findByGenre(String genre);

    //vjezba2lab

    Optional<Playlist> findByMood(String mood);


}
