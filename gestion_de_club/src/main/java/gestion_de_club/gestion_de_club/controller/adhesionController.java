package gestion_de_club.gestion_de_club.controller;

import gestion_de_club.gestion_de_club.dto.adhesionDTO;
import gestion_de_club.gestion_de_club.service.AdhesionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/adhesions")
public class adhesionController {
    private final AdhesionService adhesionService;

    public adhesionController(AdhesionService adhesionService) {
        this.adhesionService = adhesionService;
    }

    // ---------------- CREATE ----------------
    @PostMapping

    public ResponseEntity<adhesionDTO> create(@RequestBody adhesionDTO dto) {
        return ResponseEntity.ok(adhesionService.create(dto));
    }

    // ---------------- GET BY ID ----------------
    @GetMapping("/{id}")
    public ResponseEntity<adhesionDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(adhesionService.getById(id));
    }

    // ---------------- GET ALL ----------------
    @GetMapping
    public ResponseEntity<List<adhesionDTO>> getAll() {
        return ResponseEntity.ok(adhesionService.getAll());
    }

    // ---------------- UPDATE ----------------
    @PutMapping("/{id}")
    public ResponseEntity<adhesionDTO> update(
            @PathVariable Long id,
            @RequestBody adhesionDTO dto
    ) {
        return ResponseEntity.ok(adhesionService.update(id, dto));
    }

    // ---------------- DELETE ----------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        adhesionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
