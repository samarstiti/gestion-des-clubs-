package gestion_de_club.gestion_de_club.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
