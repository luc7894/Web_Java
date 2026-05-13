package hr.tvz.spotlist.spotlistapp.service;

import hr.tvz.spotlist.spotlistapp.dto.PlaylistDescriptionDTO;
import hr.tvz.spotlist.spotlistapp.dto.PlaylistMoodDTO;
import hr.tvz.spotlist.spotlistapp.dto.PlaylistPrivacyDTO;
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


    //vj2lab
    Playlist addMoodDTO(PlaylistMoodDTO dto);

    Playlist addPrivacyDTO(PlaylistPrivacyDTO dto);
    Playlist addDescriptionDTO(PlaylistDescriptionDTO dto);

    //vjezba4lab
    Optional<Playlist> update(Long id, PlaylistCommand command);
    Optional<Playlist> updateByTitle(String title, PlaylistCommand command);

}
