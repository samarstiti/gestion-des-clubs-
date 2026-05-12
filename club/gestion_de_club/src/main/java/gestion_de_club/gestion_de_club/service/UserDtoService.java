package gestion_de_club.gestion_de_club.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import gestion_de_club.gestion_de_club.dto.userDto;
import gestion_de_club.gestion_de_club.entity.user;
import gestion_de_club.gestion_de_club.repository.userRepository;
import jakarta.transaction.Transactional;
@Service
public class UserDtoService {
private final userRepository userRepository;
public UserDtoService(userRepository userRepository){
    this.userRepository=userRepository;
}

    private userDto mapToDto(user user) {
        userDto dto = new userDto();
        dto.setId(user.getId());
        dto.setNomComplet(user.getNomComplet());
        dto.setRole(user.getRole());
        dto.setEmail(user.getEmail());
        dto.setTelephone(String.valueOf(user.getTelephone()));
        dto.setMot_de_passe(user.getMot_de_passe());
        return dto;
    }


    private user mapToEntity(userDto dto) {
        user user = new user();
        user.setId(dto.getId());
        user.setNomComplet(dto.getNomComplet());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        user.setTelephone(dto.getTelephone());
        user.setMot_de_passe(dto.getMot_de_passe());
        return user;
    }
@Transactional
    public userDto save(userDto dto) {
        user user = mapToEntity(dto);
        user saved = userRepository.save(user);
        return mapToDto(saved);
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

        user existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existingUser.setNomComplet(dto.getNomComplet());
        existingUser.setEmail(dto.getEmail());
        existingUser.setRole(dto.getRole());
        existingUser.setTelephone(dto.getTelephone());
        existingUser.setMot_de_passe(dto.getMot_de_passe());

        user updated = userRepository.save(existingUser);

        return mapToDto(updated);
    }
}
