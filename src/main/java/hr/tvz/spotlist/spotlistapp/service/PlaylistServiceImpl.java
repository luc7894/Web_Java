package hr.tvz.spotlist.spotlistapp.service;

import hr.tvz.spotlist.spotlistapp.dto.PlaylistDescriptionDTO;
import hr.tvz.spotlist.spotlistapp.dto.PlaylistMoodDTO;
import hr.tvz.spotlist.spotlistapp.dto.PlaylistPrivacyDTO;
import hr.tvz.spotlist.spotlistapp.model.Playlist;
import hr.tvz.spotlist.spotlistapp.model.PlaylistCommand;
import hr.tvz.spotlist.spotlistapp.repository.PlaylistRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PlaylistServiceImpl implements PlaylistService {

    private final PlaylistRepository playlistRepository;

    public PlaylistServiceImpl(PlaylistRepository playlistRepository) {
        this.playlistRepository = playlistRepository;
    }

    @Override
    public List<Playlist> findAll() {
        return playlistRepository.findAll();
    }

    @Override
    public Optional<Playlist> findById(Long id) {
        return playlistRepository.findById(id);


    }
    @Override
    public Playlist add(Playlist playlist) {
        return playlistRepository.add(playlist);
    }

    @Override
    public List<Playlist> delete(Long id) {
        return playlistRepository.delete(id);
    }

    @Override
    public Optional<Playlist> findByTitle(String val) {
        return playlistRepository.findByTitle(val);
    }


    @Override
    public boolean duplicateCheckByTitle(String title) {
        return playlistRepository.duplicateCheckByTitle(title);
    }

    @Override
    public Playlist add(PlaylistCommand command) {
        Playlist playlist = Playlist.builder()
                .id((long) (playlistRepository.findAll().size() + 1))
                .title(command.getTitle())
                .description(command.getDescription())
                .genre(command.getGenre())
                .mood(command.getMood())
                .isPublic(command.getIsPublic())
                .createdAt(LocalDateTime.now())
                .build();
        return playlistRepository.add(playlist);
    }

    @Override
    public boolean deleteByTitle(String title) {
        return playlistRepository.deleteByTitle(title);
    }

    @Override
    public Optional<Playlist> findByGenre(String genre) {
        return playlistRepository.findByGenre(genre);
    }

    //lab2

    @Override
    public Playlist addMoodDTO(PlaylistMoodDTO dto) {
        Playlist playlist = Playlist.builder()
                .id((long) (playlistRepository.findAll().size() + 1))
                .title(dto.getTitle())
                .mood(dto.getMood())
                .description(dto.getDescription())
                .createdAt(LocalDateTime.now())
                .build();
        return playlistRepository.add(playlist);
    }

   /* @Override
    public Playlist addPrivacyDTO(PlaylistPrivacyDTO dto) {
        Playlist playlist = Playlist.builder()
                .id((long) (playlistRepository.findAll().size() + 1))
                .title(dto.getTitle())
                .isPublic(dto.getIsPublic())
                .createdAt(LocalDateTime.now())
                .build();
        return playlistRepository.add(playlist);
    }*/

    //5vjezba
    @Override
    public Playlist addPrivacyDTO(PlaylistPrivacyDTO dto) {
        return playlistRepository.addPrivacy(dto.getTitle(), dto.getIsPublic());
    }

    @Override
    public Playlist addDescriptionDTO(PlaylistDescriptionDTO dto) {
        Playlist playlist = Playlist.builder()
                .id((long) (playlistRepository.findAll().size() + 1))
                .mood(dto.getMood())
                .description(dto.getDescription())
                .createdAt(LocalDateTime.now())
                .build();
        return playlistRepository.add(playlist);
    }

    @Override
    public Optional<Playlist> update(Long id, PlaylistCommand command) {
        return playlistRepository.update(id, command);
    }

    //5vjezba
    @Override
    public Optional<Playlist> updateByTitle(String title, PlaylistCommand command) {
        return playlistRepository.updateByTitle(title, command);
    }


}
