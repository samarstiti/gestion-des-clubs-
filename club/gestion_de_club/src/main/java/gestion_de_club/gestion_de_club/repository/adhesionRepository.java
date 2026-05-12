package gestion_de_club.gestion_de_club.repository;

import gestion_de_club.gestion_de_club.entity.adhesion;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface adhesionRepository extends JpaRepository<adhesion, Long> {
    Optional<adhesion> findById(Long id);
}
