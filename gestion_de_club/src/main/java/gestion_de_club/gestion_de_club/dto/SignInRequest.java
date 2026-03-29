package gestion_de_club.gestion_de_club.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignInRequest {
    private String email;
    private String mot_de_passe;
    
}
