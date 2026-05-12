package gestion_de_club.gestion_de_club.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import gestion_de_club.gestion_de_club.entity.adhesion;

public interface adhesionRepository extends JpaRepository<adhesion, Long> {

    List<adhesion> findByUser_Id(Long userId);

    List<adhesion> findByClub_Id(Long clubId);

    boolean existsByUser_IdAndClub_Id(Long userId, Long clubId);
}