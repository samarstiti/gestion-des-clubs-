package gestion_de_club.gestion_de_club.service;

import java.util.List;

import org.springframework.stereotype.Service;

import gestion_de_club.gestion_de_club.dto.clubDto;
import gestion_de_club.gestion_de_club.entity.club;
import gestion_de_club.gestion_de_club.repository.clubRepository;
@Service
public class ClubService {

    private final clubRepository clubRepository;

    public ClubService(clubRepository clubRepository) {
        this.clubRepository = clubRepository;
    }

    // Entity -> DTO
    private clubDto mapToDto(club club) {
        clubDto dto = new clubDto();
        dto.setId(club.getId());
        dto.setNom(club.getNom());
        dto.setMail(club.getMail());
        dto.setLogo(club.getLogo());
        dto.setActif(Boolean.TRUE.equals(club.getActif()));
        dto.setDescription(club.getDescription()); // ✅ FIX
        return dto;
    }

    // DTO -> Entity
    private club mapToEntity(clubDto dto) {
        club club = new club();
        club.setId(dto.getId());
        club.setNom(dto.getNom());
        club.setMail(dto.getMail());
        club.setLogo(dto.getLogo());
        club.setActif(dto.isActif());
        club.setDescription(dto.getDescription()); // ✅ FIX
        return club;
    }

    // Save
    public clubDto save(clubDto dto) {
        club club = mapToEntity(dto);
        return mapToDto(clubRepository.save(club));
    }

    // Get all
    public List<clubDto> getAll() {
        return clubRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    // Get by id
    public clubDto getById(Long id) {
        club club = clubRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Club introuvable avec l'id : " + id));
        return mapToDto(club);
    }

    // Update
    public clubDto update(Long id, clubDto dto) {

        club existingClub = clubRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Club introuvable avec l'id : " + id));

        existingClub.setNom(dto.getNom());
        existingClub.setMail(dto.getMail());
        existingClub.setLogo(dto.getLogo());
        existingClub.setActif(dto.isActif());
        existingClub.setDescription(dto.getDescription()); // ✅ FIX

        return mapToDto(clubRepository.save(existingClub));
    }

    // Delete
    public void delete(Long id) {
        clubRepository.deleteById(id);
    }
}