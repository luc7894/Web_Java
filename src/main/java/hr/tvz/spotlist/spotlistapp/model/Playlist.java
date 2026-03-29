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



    /*validno za post


    stari post upit
    {
    "id": 3,
    "title": "Chill",
    "description": "Relaxing music",
    "genre": "Classical",
    "mood": "Calm",
    "isPublic": true,
    "createdAt": "2024-01-15T10:30:00"
}

novi post upit


dobar
{
    "title": "Jazz Night",
    "description": "Smooth jazz for evening relaxation",
    "genre": "Jazz",
    "mood": "Relaxed",
    "isPublic": true
}

404
{
    "title": "",
    "description": "test",
    "genre": "",
    "mood": "",
    "isPublic": null
}
duplikat

{
    "title": "D&b",
    "description": "test",
    "genre": "Electronic",
    "mood": "High",
    "isPublic": true
}

     */
}
