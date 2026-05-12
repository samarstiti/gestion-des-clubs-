package gestion_de_club.gestion_de_club.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class clubDto {

    private Long id;
    private  String nom;
    private String mail;
    private String logo;
    private boolean actif;
    private String description;

}
