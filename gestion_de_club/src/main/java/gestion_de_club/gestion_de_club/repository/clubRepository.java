package gestion_de_club.gestion_de_club.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import gestion_de_club.gestion_de_club.entity.club;

public interface clubRepository extends JpaRepository<club,Long> {
    @Override
    Optional<club>findById(Long id);
    
}
