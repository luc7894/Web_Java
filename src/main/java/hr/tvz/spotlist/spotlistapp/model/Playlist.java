package hr.tvz.spotlist.spotlistapp.model;

import lombok.*;

import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Playlist {

    private Long id;
    private  String  title;
    private  String   description;
    private  String genre;
    private String mood;
    private Boolean   isPublic;
    private LocalDateTime createdAt;



}
