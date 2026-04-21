package gestion_de_club.gestion_de_club.controller;

import gestion_de_club.gestion_de_club.dto.clubDto;
import gestion_de_club.gestion_de_club.service.ClubService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/clubs")
public class clubController {
    private final ClubService clubDtoService;


    public clubController(ClubService clubDtoService) {
        this.clubDtoService = clubDtoService;
    }


    @PostMapping
    public ResponseEntity<clubDto> saveClub(@RequestBody clubDto dto) {
        return ResponseEntity.ok(clubDtoService.save(dto));
    }

    // Récupérer tous les clubs
    @GetMapping
    public ResponseEntity<List<clubDto>> getAllClubs() {
        return ResponseEntity.ok(clubDtoService.getAll());
    }

    // Récupérer un club par id
    @GetMapping("/{id}")
    public ResponseEntity<clubDto> getClubById(@PathVariable Integer id) {
        return ResponseEntity.ok(clubDtoService.getById(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<clubDto> updateClub(
            @PathVariable Integer id,
            @RequestBody clubDto dto) {
        return ResponseEntity.ok(clubDtoService.update(id, dto));
    }

       @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteClub(@PathVariable Integer id) {
        clubDtoService.delete(id);
        return ResponseEntity.ok("Club supprimé avec succès");
    }
}
