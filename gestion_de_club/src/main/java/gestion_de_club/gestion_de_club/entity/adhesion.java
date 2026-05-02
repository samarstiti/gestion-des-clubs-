package gestion_de_club.gestion_de_club.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;
@Getter
@Setter
@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class adhesion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String Status;
    private LocalDate date_demande_adhesion;
    @ManyToOne
    club club;
    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.DETACH)
    user user;
}
