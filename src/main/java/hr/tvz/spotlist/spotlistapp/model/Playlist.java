package hr.tvz.spotlist.spotlistapp.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Playlist {

    private Long id;
    private  String  title;
    private  String   description;
    private  String genre;
    private String mood;
    private Boolean   isPublic;
    private LocalDateTime createdAt;
}
