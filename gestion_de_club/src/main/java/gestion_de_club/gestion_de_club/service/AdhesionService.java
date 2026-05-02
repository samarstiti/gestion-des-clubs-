package gestion_de_club.gestion_de_club.service;

import gestion_de_club.gestion_de_club.dto.adhesionDTO;
import gestion_de_club.gestion_de_club.entity.adhesion;
import gestion_de_club.gestion_de_club.entity.club;
import gestion_de_club.gestion_de_club.entity.user;
import gestion_de_club.gestion_de_club.repository.adhesionRepository;
import gestion_de_club.gestion_de_club.repository.clubRepository;
import gestion_de_club.gestion_de_club.repository.userRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdhesionService {
    private final adhesionRepository adhesionRepository;
    private final clubRepository clubRepository;
    private final userRepository userRepository;

    public AdhesionService(
            adhesionRepository adhesionRepository,
            clubRepository clubRepository,
            userRepository userRepository
    ) {
        this.adhesionRepository = adhesionRepository;
        this.clubRepository = clubRepository;
        this.userRepository = userRepository;
    }

    // -------- MAPPER --------
    private adhesionDTO mapToDTO(adhesion a) {
        return adhesionDTO.builder()
                .id(a.getId())
                .status(a.getStatus())
                .dateDemandeAdhesion(a.getDate_demande_adhesion())
                .clubId(a.getId())
                .userId(a.getUser().getId())
                .build();
    }
@Transactional
    public adhesionDTO create(adhesionDTO dto) {

        club club = clubRepository.findById(dto.getClubId())
                .orElseThrow(() -> new RuntimeException("Club introuvable"));

        user user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User introuvable"));

        adhesion adhesion = new adhesion();
        adhesion.setStatus(dto.getStatus());
        adhesion.setDate_demande_adhesion(dto.getDateDemandeAdhesion());
        adhesion.setClub(club);
        adhesion.setUser(user);

        return mapToDTO(adhesionRepository.save(adhesion));
    }

@Transactional
    public adhesionDTO getById(Long id) {
        return mapToDTO(
                adhesionRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Adhésion introuvable"))
        );
    }

@Transactional
    public List<adhesionDTO> getAll() {
        return adhesionRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

@Transactional
    public adhesionDTO update(Long id, adhesionDTO dto) {

        adhesion adhesion = adhesionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Adhésion introuvable"));

        club club = clubRepository.findById(dto.getClubId())
                .orElseThrow(() -> new RuntimeException("Club introuvable"));

        user user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User introuvable"));

        adhesion.setStatus(dto.getStatus());
        adhesion.setDate_demande_adhesion(dto.getDateDemandeAdhesion());
        adhesion.setClub(club);
        adhesion.setUser(user);

        return mapToDTO(adhesionRepository.save(adhesion));
    }

@Transactional
    public void delete(Long id) {
        adhesionRepository.deleteById(id);
    }
}
