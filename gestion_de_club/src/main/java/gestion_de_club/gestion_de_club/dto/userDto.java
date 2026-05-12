package gestion_de_club.gestion_de_club.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class userDto {
    private  Long id ;
    private  String nomComplet;
    private String email;
    private String telephone;
    private String mot_de_passe;
    private String role;
    private String nomClub;
    private Long idClub;

}
