package gestion_de_club.gestion_de_club.repository;

import gestion_de_club.gestion_de_club.entity.club;

import gestion_de_club.gestion_de_club.entity.user;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface clubRepository extends JpaRepository<club,Integer> {
    Optional<club>findById(Integer id);
}
