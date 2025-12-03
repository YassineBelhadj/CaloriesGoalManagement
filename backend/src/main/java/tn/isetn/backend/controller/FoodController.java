package tn.isetn.backend.controller;

import tn.isetn.backend.entity.Food;
import tn.isetn.backend.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/foods")
@CrossOrigin(origins = "http://localhost:3000")
public class FoodController {

    @Autowired
    private MenuService menuService;

    // Supprime TOUTES les méthodes sauf getSuggestedFoods

    @GetMapping("/suggestions")
    public ResponseEntity<List<Food>> getSuggestedFoods(
            @RequestParam Long userId,
            @RequestParam String goal) {
        return ResponseEntity.ok(menuService.getSuggestedFoods(userId, goal));
    }

    // Ajoute seulement cette méthode si besoin
    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Food API fonctionne!");
    }
}