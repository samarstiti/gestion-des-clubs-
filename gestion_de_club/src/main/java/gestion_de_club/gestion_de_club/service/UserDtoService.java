package gestion_de_club.gestion_de_club.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import gestion_de_club.gestion_de_club.dto.userDto;
import gestion_de_club.gestion_de_club.entity.club;
import gestion_de_club.gestion_de_club.entity.user;
import gestion_de_club.gestion_de_club.repository.clubRepository;
import gestion_de_club.gestion_de_club.repository.userRepository;
import jakarta.transaction.Transactional;

@Service
public class UserDtoService {

    private final userRepository userRepository;
    private final clubRepository clubRepository; // ✅ AJOUT IMPORTANT

    public UserDtoService(userRepository userRepository,
                          clubRepository clubRepository) {
        this.userRepository = userRepository;
        this.clubRepository = clubRepository;
    }

    // ================= MAPPING =================

    private userDto mapToDto(user user) {
        userDto dto = new userDto();

        dto.setId(user.getId());
        dto.setNomComplet(user.getNomComplet());
        dto.setEmail(user.getEmail());
        dto.setTelephone(user.getTelephone());
        dto.setRole(user.getRole());
        dto.setMot_de_passe(user.getMot_de_passe());

        if (user.getClub() != null) {
            dto.setIdClub(user.getClub().getId());
            dto.setNomClub(user.getClub().getNom());
        }

        return dto;
    }

    private user mapToEntity(userDto dto) {
        user user = new user();

        user.setId(dto.getId());
        user.setNomComplet(dto.getNomComplet());
        user.setEmail(dto.getEmail());
        user.setTelephone(dto.getTelephone());
        user.setRole(dto.getRole());
        user.setMot_de_passe(dto.getMot_de_passe());

        if (dto.getIdClub() != null) {
            club club = new club();
            club.setId(dto.getIdClub());
            user.setClub(club);
        }

        return user;
    }

    // ================= CRUD =================

    @Transactional
    public userDto save(userDto dto) {
        user user = mapToEntity(dto);
        return mapToDto(userRepository.save(user));
    }

    @Transactional
    public List<userDto> getAll() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public userDto getById(Long id) {
        user user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDto(user);
    }

    @Transactional
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    @Transactional
    public userDto update(Long id, userDto dto) {

        user user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setNomComplet(dto.getNomComplet());
        user.setEmail(dto.getEmail());
        user.setTelephone(dto.getTelephone());
        user.setRole(dto.getRole());
        user.setMot_de_passe(dto.getMot_de_passe());

        if (dto.getIdClub() != null) {
            club club = new club();
            club.setId(dto.getIdClub());
            user.setClub(club);
        } else {
            user.setClub(null);
        }

        return mapToDto(userRepository.save(user));
    }

    // ================= ASSIGN CLUB =================

 @Transactional
public userDto assignClub(Long userId, Long clubId) {

    user user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User introuvable"));

    club club = clubRepository.findById(clubId)
            .orElseThrow(() -> new RuntimeException("Club introuvable"));

    user.setClub(club);

    userRepository.save(user);

    return mapToDto(user);
}
}