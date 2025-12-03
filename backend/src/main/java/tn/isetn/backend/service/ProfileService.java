package tn.isetn.backend.service;

import tn.isetn.backend.dto.ProfileRequest;
import tn.isetn.backend.dto.ProfileResponse;
import tn.isetn.backend.entity.User;
import tn.isetn.backend.entity.UserProfile;
import tn.isetn.backend.repository.UserProfileRepository;
import tn.isetn.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ProfileService {

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    private UserRepository userRepository;

    public ProfileResponse createOrUpdateProfile(String username, ProfileRequest request) {
        // IMPORTANT : Trouver OU CRÉER l'utilisateur
        User user = userRepository.findByUsername(username)
                .orElseGet(() -> {
                    // Créer l'utilisateur s'il n'existe pas
                    User newUser = new User(username, "defaultPass123");
                    return userRepository.save(newUser);
                });

        // Calculer les objectifs nutritionnels
        NutritionGoals goals = calculateNutritionGoals(request);

        // Créer ou mettre à jour le profil
        UserProfile profile = userProfileRepository.findByUser(user)
                .orElse(new UserProfile());

        profile.setUser(user);
        profile.setAge(request.getAge());
        profile.setWeight(request.getWeight());
        profile.setHeight(request.getHeight());
        profile.setGender(request.getGender());
        profile.setActivityLevel(request.getActivityLevel());
        profile.setGoal(request.getGoal());
        profile.setDurationDays(request.getDurationDays());
        profile.setDailyCalories(goals.getDailyCalories());
        profile.setProteinGoal(goals.getProteinGoal());
        profile.setCarbsGoal(goals.getCarbsGoal());
        profile.setFatGoal(goals.getFatGoal());

        userProfileRepository.save(profile);

        // Créer la réponse
        ProfileResponse response = new ProfileResponse();
        response.setMessage("Profil mis à jour avec succès pour " + username);
        response.setDailyCalories(goals.getDailyCalories());
        response.setProteinGoal(goals.getProteinGoal());
        response.setCarbsGoal(goals.getCarbsGoal());
        response.setFatGoal(goals.getFatGoal());
        response.setDurationDays(request.getDurationDays());

        return response;
    }

    // AJOUTE TOUTES CES MÉTHODES :
    private NutritionGoals calculateNutritionGoals(ProfileRequest request) {
        // 1. Calcul du Métabolisme de Base (BMR)
        double bmr = calculateBMR(request);

        // 2. Multiplicateur d'activité
        double activityMultiplier = getActivityMultiplier(request.getActivityLevel());
        double maintenanceCalories = bmr * activityMultiplier;

        // 3. Ajustement selon l'objectif
        double targetCalories = adjustForGoal(maintenanceCalories, request.getGoal());

        // 4. Calcul des macronutriments
        return calculateMacros(targetCalories, request.getGoal());
    }

    private double calculateBMR(ProfileRequest request) {
        if ("MALE".equals(request.getGender())) {
            return 88.362 + (13.397 * request.getWeight()) +
                    (4.799 * request.getHeight()) - (5.677 * request.getAge());
        } else {
            return 447.593 + (9.247 * request.getWeight()) +
                    (3.098 * request.getHeight()) - (4.330 * request.getAge());
        }
    }

    private double getActivityMultiplier(String activityLevel) {
        return switch (activityLevel) {
            case "SEDENTARY" -> 1.2;
            case "LIGHT" -> 1.375;
            case "MODERATE" -> 1.55;
            case "ACTIVE" -> 1.725;
            case "VERY_ACTIVE" -> 1.9;
            default -> 1.2;
        };
    }

    private double adjustForGoal(double maintenanceCalories, String goal) {
        return switch (goal) {
            case "MUSCLE_GAIN" -> maintenanceCalories + 300; // Surplus
            case "FAT_LOSS" -> maintenanceCalories - 500;    // Déficit
            default -> maintenanceCalories;                 // Maintien
        };
    }

    private NutritionGoals calculateMacros(double calories, String goal) {
        NutritionGoals goals = new NutritionGoals();
        goals.setDailyCalories(Math.round(calories));

        if ("MUSCLE_GAIN".equals(goal)) {
            // 30% protéines, 50% glucides, 20% lipides
            goals.setProteinGoal(Math.round((calories * 0.30) / 4)); // 4 cal/g
            goals.setCarbsGoal(Math.round((calories * 0.50) / 4));   // 4 cal/g
            goals.setFatGoal(Math.round((calories * 0.20) / 9));     // 9 cal/g
        } else if ("FAT_LOSS".equals(goal)) {
            // 40% protéines, 40% glucides, 20% lipides
            goals.setProteinGoal(Math.round((calories * 0.40) / 4));
            goals.setCarbsGoal(Math.round((calories * 0.40) / 4));
            goals.setFatGoal(Math.round((calories * 0.20) / 9));
        } else {
            // 30% protéines, 50% glucides, 20% lipides (maintien)
            goals.setProteinGoal(Math.round((calories * 0.30) / 4));
            goals.setCarbsGoal(Math.round((calories * 0.50) / 4));
            goals.setFatGoal(Math.round((calories * 0.20) / 9));
        }

        return goals;
    }

    // Classe interne pour les calculs
    private static class NutritionGoals {
        private double dailyCalories;
        private double proteinGoal;
        private double carbsGoal;
        private double fatGoal;

        public double getDailyCalories() { return dailyCalories; }
        public void setDailyCalories(double dailyCalories) { this.dailyCalories = dailyCalories; }

        public double getProteinGoal() { return proteinGoal; }
        public void setProteinGoal(double proteinGoal) { this.proteinGoal = proteinGoal; }

        public double getCarbsGoal() { return carbsGoal; }
        public void setCarbsGoal(double carbsGoal) { this.carbsGoal = carbsGoal; }

        public double getFatGoal() { return fatGoal; }
        public void setFatGoal(double fatGoal) { this.fatGoal = fatGoal; }
    }
}