
package gestion_de_club.gestion_de_club.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import gestion_de_club.gestion_de_club.dto.adhesionDTO;
import gestion_de_club.gestion_de_club.entity.adhesion;
import gestion_de_club.gestion_de_club.entity.club;
import gestion_de_club.gestion_de_club.entity.user;
import gestion_de_club.gestion_de_club.repository.adhesionRepository;
import gestion_de_club.gestion_de_club.repository.clubRepository;
import gestion_de_club.gestion_de_club.repository.userRepository;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class AdhesionService {

    private final adhesionRepository adhesionRepo;
    private final clubRepository clubRepo;
    private final userRepository userRepo;

    public AdhesionService(
            adhesionRepository adhesionRepo,
            clubRepository clubRepo,
            userRepository userRepo
    ) {
        this.adhesionRepo = adhesionRepo;
        this.clubRepo = clubRepo;
        this.userRepo = userRepo;
    }

   @Transactional
    public adhesionDTO create(adhesionDTO dto) {

        if (dto.getUserId() == null || dto.getClubId() == null) {
            throw new RuntimeException("userId ou clubId manquant");
        }

        boolean existe = adhesionRepo.existsByUser_IdAndClub_Id(
                dto.getUserId(),
                dto.getClubId()
        );

        if (existe) {
            throw new RuntimeException("Demande déjà envoyée");
        }

        club c = clubRepo.findById(dto.getClubId())
                .orElseThrow(() -> new RuntimeException("Club introuvable"));

        user u = userRepo.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User introuvable"));

        adhesion a = new adhesion();

        a.setClub(c);
        a.setUser(u);
        a.setStatus("EN_ATTENTE");
        a.setDateDemandeAdhesion(LocalDate.now());

        adhesion saved = adhesionRepo.save(a);

        return mapToDTO(saved);
    }

    // ================= UPDATE STATUS =================
    @Transactional
    public adhesionDTO updateStatus(Long id, String status) {

        adhesion a = adhesionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Adhésion introuvable"));

        if (a.getUser() == null) {
            throw new RuntimeException("User null");
        }

        if (a.getClub() == null) {
            throw new RuntimeException("Club null");
        }

        a.setStatus(status);

        // ================= ACCEPTER =================
        if ("ACCEPTE".equals(status)) {

            user u = userRepo.findById(a.getUser().getId())
                    .orElseThrow(() -> new RuntimeException("User introuvable"));

            club c = clubRepo.findById(a.getClub().getId())
                    .orElseThrow(() -> new RuntimeException("Club introuvable"));

            u.setClub(c);

            userRepo.save(u);
        }

        adhesion saved = adhesionRepo.save(a);

        return mapToDTO(saved);
    }

    // ================= GET BY USER =================
    @Transactional
    public List<adhesionDTO> getByUser(Long userId) {

        return adhesionRepo.findByUser_Id(userId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // ================= GET BY CLUB =================
    @Transactional
    public List<adhesionDTO> getByClub(Long clubId) {

        return adhesionRepo.findByClub_Id(clubId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // ================= DELETE =================
    @Transactional
    public void delete(Long id) {

        adhesionRepo.deleteById(id);
    }

    // ================= DTO =================
    
    private adhesionDTO mapToDTO(adhesion a) {

        return adhesionDTO.builder()
                .id(a.getId())
                .status(a.getStatus())
                .dateDemandeAdhesion(a.getDateDemandeAdhesion())
                .userId(a.getUser().getId())
                .clubId(a.getClub().getId())
                .username(a.getUser().getNomComplet())
                .clubName(a.getClub().getNom())
                .build();
    }}

