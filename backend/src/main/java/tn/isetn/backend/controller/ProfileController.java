package tn.isetn.backend.controller;

import tn.isetn.backend.dto.ProfileRequest;
import tn.isetn.backend.dto.ProfileResponse;
import tn.isetn.backend.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:3000")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @PostMapping("/setup")
    public ResponseEntity<ProfileResponse> setupProfile(@RequestBody ProfileRequest request) {
        // Utiliser "default-user" qui sera créé automatiquement si besoin
        String username = "default-user";

        ProfileResponse response = profileService.createOrUpdateProfile(username, request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/setup-with-user")
    public ResponseEntity<ProfileResponse> setupProfileWithUser(
            @RequestParam("username") String username,
            @RequestBody ProfileRequest request) {

        ProfileResponse response = profileService.createOrUpdateProfile(username, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Profile API fonctionne!");
    }
}