package tn.isetn.backend.controller;

import tn.isetn.backend.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/menu")
@CrossOrigin(origins = "http://localhost:3000")
public class MenuController {

    @Autowired
    private MenuService menuService;

    // Récupérer le menu de l'utilisateur
    @GetMapping
    public ResponseEntity<Map<String, Object>> getUserMenu(@RequestParam Long userId) {
        Map<String, Object> menu = menuService.getMenuWithDetails(userId);
        return ResponseEntity.ok(menu);
    }

    // Ajouter un aliment au menu
    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addFoodToMenu(
            @RequestParam Long userId,
            @RequestParam Long foodId,
            @RequestParam String mealType) {

        Map<String, Object> updatedMenu = menuService.addFoodToMenu(userId, foodId, mealType);
        return ResponseEntity.ok(updatedMenu);
    }

    // Retirer un aliment du menu
    @DeleteMapping("/remove")
    public ResponseEntity<Map<String, Object>> removeFoodFromMenu(
            @RequestParam Long userId,
            @RequestParam Long foodId,
            @RequestParam String mealType) {

        Map<String, Object> updatedMenu = menuService.removeFoodFromMenu(userId, foodId, mealType);
        return ResponseEntity.ok(updatedMenu);
    }

    // Récupérer les aliments suggérés selon l'objectif (CORRIGÉ)
    @GetMapping("/suggestions")
    public ResponseEntity<?> getSuggestedFoods(
            @RequestParam Long userId,   // AJOUTÉ
            @RequestParam String goal) {

        return ResponseEntity.ok(menuService.getSuggestedFoods(userId, goal)); // 2 paramètres
    }

    // Tester l'API
    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Menu API fonctionne!");
    }
}