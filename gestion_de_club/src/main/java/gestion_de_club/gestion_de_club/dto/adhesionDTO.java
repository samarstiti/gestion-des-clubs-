package gestion_de_club.gestion_de_club.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class adhesionDTO {

    private Long id;
    private String status;
    private LocalDate dateDemandeAdhesion;

    private Long clubId;
    private Long userId;

    private String clubName;
    private String username;
}