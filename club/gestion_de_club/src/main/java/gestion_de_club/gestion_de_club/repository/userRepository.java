package gestion_de_club.gestion_de_club.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import gestion_de_club.gestion_de_club.entity.user;

public interface userRepository extends JpaRepository<user,Long>{
    Optional<user> findByEmail(String email);

    void deleteByEmail(String email);
}
