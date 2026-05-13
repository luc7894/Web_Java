package hr.tvz.spotlist.spotlistapp.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class PlaylistDescriptionDTO {


    @NotBlank(message = "Raspoloženje ne smije biti prazano")
    private String mood;

    @Size(max = 10, message = "Opis ne smije biti duži od 10 znakova")
    private  String   description;


}
