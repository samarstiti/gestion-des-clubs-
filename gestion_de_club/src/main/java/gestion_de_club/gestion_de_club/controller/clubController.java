package gestion_de_club.gestion_de_club.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gestion_de_club.gestion_de_club.dto.clubDto;
import gestion_de_club.gestion_de_club.service.ClubService;
@RestController
@RequestMapping("/api/clubs")
public class clubController {

    private final ClubService clubService;

    public clubController(ClubService clubService) {
        this.clubService = clubService;
    }

    @PostMapping
    public ResponseEntity<clubDto> saveClub(@RequestBody clubDto dto) {
        return ResponseEntity.ok(clubService.save(dto));
    }

    @GetMapping
    public ResponseEntity<List<clubDto>> getAllClubs() {
        return ResponseEntity.ok(clubService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<clubDto> getClubById(@PathVariable Long id) {
        return ResponseEntity.ok(clubService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<clubDto> updateClub(
            @PathVariable Long id,
            @RequestBody clubDto dto) {

        return ResponseEntity.ok(clubService.update(id, dto));
        
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteClub(@PathVariable Long id) {
        clubService.delete(id);
        return ResponseEntity.ok("Club supprimé avec succès");
    }
}