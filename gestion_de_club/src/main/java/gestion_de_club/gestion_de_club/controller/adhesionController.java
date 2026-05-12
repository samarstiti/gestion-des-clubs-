package gestion_de_club.gestion_de_club.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gestion_de_club.gestion_de_club.dto.adhesionDTO;
import gestion_de_club.gestion_de_club.service.AdhesionService;

@RestController
@RequestMapping("/api/adhesions")
@CrossOrigin(origins = "http://localhost:4200")
public class adhesionController {

    private final AdhesionService service;

    public adhesionController(AdhesionService service) {
        this.service = service;
    }

    @PostMapping
    public adhesionDTO create(@RequestBody adhesionDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/user/{id}")
    public List<adhesionDTO> byUser(@PathVariable Long id) {
        return service.getByUser(id);
    }

    @GetMapping("/club/{id}")
    public List<adhesionDTO> byClub(@PathVariable Long id) {
        return service.getByClub(id);
    }

    @PutMapping("/{id}/accepter")
    public adhesionDTO accepter(@PathVariable Long id) {
        return service.updateStatus(id, "ACCEPTE");
    }

    @PutMapping("/{id}/refuser")
    public adhesionDTO refuser(@PathVariable Long id) {
        return service.updateStatus(id, "REFUSE");
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}