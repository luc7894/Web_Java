package hr.tvz.spotlist.spotlistapp.repository;

import hr.tvz.spotlist.spotlistapp.dto.PlaylistMoodDTO;
import hr.tvz.spotlist.spotlistapp.model.Playlist;
import hr.tvz.spotlist.spotlistapp.model.PlaylistCommand;

import java.util.List;
import java.util.Optional;

public interface PlaylistRepository {

    List<Playlist> findAll();
    Optional<Playlist> findById(Long id);
    Optional<Playlist> findByTitle(String val);
    Playlist add(Playlist playlist);
    List<Playlist> delete(Long id);

    boolean duplicateCheckByTitle(String title);


    Optional<Playlist> findByGenre(String genre);

    //vjezba2lab

    Optional<Playlist> findByMood(String mood);

    //dodati update nisam

    Optional<Playlist> update(Long id, PlaylistCommand command);


    //5vjezba
    boolean deleteByTitle(String title);
    Playlist addPrivacy(String title, Boolean isPublic);
    Optional<Playlist> updateByTitle(String title, PlaylistCommand command);


}
