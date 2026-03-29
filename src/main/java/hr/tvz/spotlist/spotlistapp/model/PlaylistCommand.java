package hr.tvz.spotlist.spotlistapp.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlaylistCommand {

    @NotBlank(message = "Naziv ne smije biti prazan")
    private String title;

    @Size(max = 500, message = "Opis ne smije biti duži od 500 znakova")
    private String description;

    @NotBlank(message = "Žanr ne smije biti prazan")
    private String genre;

    @NotBlank(message = "Raspoloženje ne smije biti prazno")
    private String mood;

    @NotNull(message = "isPublic ne smije biti null")
    private Boolean isPublic;



}
