package hr.tvz.spotlist.spotlistapp.service;

import hr.tvz.spotlist.spotlistapp.model.Playlist;
import hr.tvz.spotlist.spotlistapp.repository.PlaylistRepository;
import hr.tvz.spotlist.spotlistapp.service.PlaylistService;
import org.springframework.stereotype.Service;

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
}
