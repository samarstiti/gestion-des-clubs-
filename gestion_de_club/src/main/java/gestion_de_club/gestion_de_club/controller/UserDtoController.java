package gestion_de_club.gestion_de_club.controller;

import gestion_de_club.gestion_de_club.dto.userDto;
import gestion_de_club.gestion_de_club.service.UserDtoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserDtoController {

    private final UserDtoService userDtoService;

    public UserDtoController(UserDtoService userDtoService) {
        this.userDtoService = userDtoService;
    }

    // 🔥 GET ALL (OBLIGATOIRE pour Angular)
    @GetMapping
    public List<userDto> getAllUsers() {
        return userDtoService.getAll();
    }

    // 🔥 GET BY ID
    @GetMapping("/{id}")
    public userDto getUserById(@PathVariable Long id) {
        return userDtoService.getById(id);
    }

    // 🔥 UPDATE USER
    @PutMapping("/{id}")
    public userDto update(@PathVariable Long id, @RequestBody userDto dto) {
        return userDtoService.update(id, dto);
    }

    // 🔥 DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userDtoService.delete(id);
    }

    // 🔥 ASSIGN CLUB
    @PutMapping("/assign-club/{userId}/{clubId}")
    public userDto assignClub(
            @PathVariable Long userId,
            @PathVariable Long clubId
    ) {
        return userDtoService.assignClub(userId, clubId);
    }
}