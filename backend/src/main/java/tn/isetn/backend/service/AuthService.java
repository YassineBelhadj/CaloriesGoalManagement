package tn.isetn.backend.service;

import tn.isetn.backend.dto.AuthResponse;
import tn.isetn.backend.dto.LoginRequest;
import tn.isetn.backend.dto.RegisterRequest;
import tn.isetn.backend.entity.User;
import tn.isetn.backend.entity.UserProfile;
import tn.isetn.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    // Inscription SIMPLIFIÉE (sans cryptage pour l'instant)
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username déjà pris");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword()); // Pas de cryptage pour test

        // Créer un UserProfile vide associé
        UserProfile profile = new UserProfile();
        profile.setUser(user);
        user.setUserProfile(profile);

        userRepository.save(user);

        return new AuthResponse("token-" + user.getId(), user.getUsername());
    }

    // Connexion SIMPLIFIÉE
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // Comparaison simple (sans cryptage)
        if (!request.getPassword().equals(user.getPassword())) {
            throw new RuntimeException("Mot de passe incorrect");
        }

        return new AuthResponse("token-" + user.getId(), user.getUsername());
    }
}