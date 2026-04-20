package gestion_de_club.gestion_de_club.service;

import gestion_de_club.gestion_de_club.dto.clubDto;
import gestion_de_club.gestion_de_club.entity.club;
import gestion_de_club.gestion_de_club.repository.clubRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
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
        return club;
    }

    // Save
    public clubDto save(clubDto dto) {
        club club = mapToEntity(dto);
        club savedClub = clubRepository.save(club);
        return mapToDto(savedClub);
    }

    // Get all
    public List<clubDto> getAll() {
        return clubRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    // Get by id
    public clubDto getById(Integer id) {
        club club = clubRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Club introuvable avec l'id : " + id));
        return mapToDto(club);
    }

    // Update
    public clubDto update(Integer id, clubDto dto) {
        club existingClub = clubRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Club introuvable avec l'id : " + id));

        existingClub.setNom(dto.getNom());
        existingClub.setMail(dto.getMail());
        existingClub.setLogo(dto.getLogo());
        existingClub.setActif(dto.isActif());


        club updatedClub = clubRepository.save(existingClub);
        return mapToDto(updatedClub);
    }

    // Delete
    public void delete(Integer id) {
        if (!clubRepository.existsById(id)) {
            throw new RuntimeException("Club introuvable avec l'id : " + id);
        }
        clubRepository.deleteById(id);
    }
}
