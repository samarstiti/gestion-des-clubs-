package gestion_de_club.gestion_de_club.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import gestion_de_club.gestion_de_club.dto.userDto;
import gestion_de_club.gestion_de_club.service.UserDtoService;

@RestController
@RequestMapping("api/users")
public class UserDtoController {
private final UserDtoService userDtoService;
public UserDtoController(UserDtoService userDtoService){
    this.userDtoService=userDtoService;
}
  
    @PostMapping
    public userDto createUser(@RequestBody userDto userDto) {
        return userDtoService.save(userDto);
    }


    @GetMapping
    public List<userDto> getAllUsers() {
        return userDtoService.getAll();
    }

   
    @GetMapping("/{id}")
    public userDto getUserById(@PathVariable Long id) {
        return userDtoService.getById(id);
    }


    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userDtoService.delete(id);
    }
    @PutMapping("/{id}")
    public userDto update(@PathVariable Long id, @RequestBody userDto dto) {
        return userDtoService.update(id, dto);
    }
}
