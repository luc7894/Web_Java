package hr.tvz.spotlist.spotlistapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class PlaylistPrivacyDTO {

    @NotBlank(message = "Naziv ne smije biti prazan")
    private  String  title;

    @NotNull(message = "isPublic ne smije biti null")
     private Boolean   isPublic;

}
