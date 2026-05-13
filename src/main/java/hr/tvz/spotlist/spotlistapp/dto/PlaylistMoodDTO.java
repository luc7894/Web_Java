package hr.tvz.spotlist.spotlistapp.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class PlaylistMoodDTO {

    @NotBlank(message = "Naziv ne smije biti prazan")
    private String title;

    @NotBlank(message = "Raspoloženje ne smije biti prazano")
    private String mood;

    @Size(max = 200, message = "Opis ne smije biti duži od 200 znakova")
    private  String   description;
}
