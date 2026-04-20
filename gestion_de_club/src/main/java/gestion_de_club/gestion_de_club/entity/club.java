package gestion_de_club.gestion_de_club.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

@Getter
@Setter
@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class club {
    @Id
    @GeneratedValue
    Integer id;
    String nom;
    String mail;
    String logo;
    Boolean actif = true;
}
