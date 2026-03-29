package hr.tvz.spotlist.spotlistapp.service;

import hr.tvz.spotlist.spotlistapp.model.Playlist;
import hr.tvz.spotlist.spotlistapp.model.PlaylistCommand;

import java.util.List;
import java.util.Optional;

public interface PlaylistService {

    List<Playlist> findAll();
    Optional<Playlist> findById(Long id);
    Playlist add(Playlist playlist);
    List<Playlist> delete(Long id);
    Optional<Playlist> findByTitle(String val);

    boolean duplicateCheckByTitle(String title);
    Playlist add(PlaylistCommand command);
    boolean deleteByTitle(String title);
    Optional<Playlist> findByGenre(String genre);
}
