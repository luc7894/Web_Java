package hr.tvz.spotlist.spotlistapp.controller;

import hr.tvz.spotlist.spotlistapp.dto.PlaylistDescriptionDTO;
import hr.tvz.spotlist.spotlistapp.dto.PlaylistMoodDTO;
import hr.tvz.spotlist.spotlistapp.dto.PlaylistPrivacyDTO;
import hr.tvz.spotlist.spotlistapp.model.Playlist;
import hr.tvz.spotlist.spotlistapp.model.PlaylistCommand;
import hr.tvz.spotlist.spotlistapp.service.PlaylistService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {

    private final PlaylistService playlistService;


    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }


    @GetMapping
    public ResponseEntity<List<Playlist>> getPlaylists() {
        return ResponseEntity.ok(playlistService.findAll());
    }


    @GetMapping("/{id}")
    public ResponseEntity<Playlist> getPlaylistById(@PathVariable Long id) {
        return playlistService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("title/{title}")
    public ResponseEntity<Playlist> getPlaylistByTitle(@PathVariable String title) {

        return playlistService.findByTitle(title)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }

   /* @PostMapping
    public ResponseEntity<Playlist> addPlaylist(@RequestBody Playlist playlist) {
        Playlist addedPlaylist= this.playlistService.add(playlist);
        return new ResponseEntity<>(addedPlaylist, HttpStatus.CREATED);

    }*/

    /*@DeleteMapping("/{id}")
    public List<Playlist> delete(@PathVariable String id)
    {
        return (List<Playlist>) this.playlistService.delete(Long.parseLong(id));

    }*/

    @PostMapping
    public ResponseEntity<Playlist> addPlaylist(@Valid @RequestBody PlaylistCommand command) {
        if (playlistService.duplicateCheckByTitle(command.getTitle())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409
        }
        Playlist added = playlistService.add(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(added); // 201
    }

    //boolean koristim zbog ovih contenta

    @DeleteMapping("/{title}")
    public ResponseEntity<Void> deleteByTitle(@PathVariable String title) {
        boolean deleted = playlistService.deleteByTitle(title);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("genre/{genre}")
    public ResponseEntity<Playlist> getPlaylistByGenre(@PathVariable String genre) {

        return playlistService.findByGenre(genre)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }

    //vjezba2 labos post+bean



    @PostMapping("/mood")
    public ResponseEntity<Playlist> addPlaylist(@Valid @RequestBody PlaylistMoodDTO moodDTO) {
        if (playlistService.duplicateCheckByTitle(moodDTO.getTitle())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        Playlist added = playlistService.addMoodDTO(moodDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(added);
    }

    @PostMapping("/privacy")
    public ResponseEntity<Playlist> addPlaylist(@Valid @RequestBody PlaylistPrivacyDTO privacyDTO) {
        if (playlistService.duplicateCheckByTitle(privacyDTO.getTitle())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        Playlist added = playlistService.addPrivacyDTO(privacyDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(added);
    }

    @PostMapping("/description")
    public ResponseEntity<Playlist> addPlaylist(@Valid @RequestBody PlaylistDescriptionDTO descriptionDTO) {

        Playlist added = playlistService.addDescriptionDTO(descriptionDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(added);
    }


    // UPDATE ali s PUT

    @PutMapping("/{id}")
    public ResponseEntity<Playlist> update(@PathVariable Long id,
                                           @Valid @RequestBody PlaylistCommand command) {
        return playlistService.update(id, command)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    //UPDATE s PATCH ako ce mi trebat

   /* @PatchMapping("/{id}")
    public ResponseEntity<Playlist> update(@PathVariable Long id,
                                           @RequestBody PlaylistCommand command) {
        return playlistService.update(id, command)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }*/

    //5vjezba novi update
    @PutMapping("/title/{title:.+}")
    public ResponseEntity<Playlist> updateByTitle(
            @PathVariable String title,
            @Valid @RequestBody PlaylistCommand command
    ) {

        String decodedTitle = URLDecoder.decode(title, StandardCharsets.UTF_8);

        return playlistService.updateByTitle(decodedTitle, command)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
