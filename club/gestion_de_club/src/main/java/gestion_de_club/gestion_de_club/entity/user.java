package gestion_de_club.gestion_de_club.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="users")
public class user {
    @Id
    @GeneratedValue
    private  Long id ;
    private  String nomComplet;
    private String email;
    private String telephone;
    private String mot_de_passe;
    private String role;
}
