package gestion_de_club.gestion_de_club.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import gestion_de_club.gestion_de_club.dto.SignInRequest;
import gestion_de_club.gestion_de_club.dto.SignUpRequest;
import gestion_de_club.gestion_de_club.dto.userDto;
import gestion_de_club.gestion_de_club.entity.user;
import gestion_de_club.gestion_de_club.repository.userRepository;
import jakarta.transaction.Transactional;

import java.util.Optional;

@Service
public class AuthService {

    private final userRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(userRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public userDto signin(SignInRequest request) {
        user user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        // Vérification du mot de passe
        if (!passwordEncoder.matches(request.getMot_de_passe(), user.getMot_de_passe())) {
            throw new RuntimeException("Invalid credentials");
        }

        // Remplissage du DTO (ne jamais renvoyer le mot de passe en clair)
        userDto userDTO = new userDto();
        userDTO.setId(user.getId());
        userDTO.setNomComplet(user.getNomComplet());
        userDTO.setEmail(user.getEmail());
        userDTO.setTelephone(user.getTelephone());
        userDTO.setRole(user.getRole());

        return userDTO;
    }

    @Transactional
    public user signup(SignUpRequest request) {
        Optional<user> existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser.isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        // Création de l'utilisateur
        user newUser = user.builder()
                .nomComplet(request.getNomComplet())
                .email(request.getEmail())
                .mot_de_passe(passwordEncoder.encode(request.getMot_de_passe()))
                .telephone(request.getTelephone())
                .role(request.getRole())
                .build();

        return userRepository.save(newUser);
    }
}