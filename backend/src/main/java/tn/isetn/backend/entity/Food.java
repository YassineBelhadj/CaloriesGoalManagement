package tn.isetn.backend.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "foods")
public class Food {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnore // Pour éviter les références circulaires dans JSON
    private User user; // NULL = aliment de base, NOT NULL = aliment personnel

    @Column(nullable = false)
    private String name;

    private String category; // "PROTEIN", "CARB", "FAT", "VEGETABLE", "FRUIT", "DAIRY"

    private double calories;
    private double protein;
    private double carbs;
    private double fat;

    // Constructeur vide
    public Food() {}

    // Constructeur pour aliments DE BASE (user = null)
    public Food(String name, String category, double calories,
                double protein, double carbs, double fat) {
        this.name = name;
        this.category = category;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.user = null; // Aliment de base
    }

    // Constructeur pour aliments PERSONNELS
    public Food(User user, String name, String category, double calories,
                double protein, double carbs, double fat) {
        this.user = user;
        this.name = name;
        this.category = category;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getCalories() { return calories; }
    public void setCalories(double calories) { this.calories = calories; }

    public double getProtein() { return protein; }
    public void setProtein(double protein) { this.protein = protein; }

    public double getCarbs() { return carbs; }
    public void setCarbs(double carbs) { this.carbs = carbs; }

    public double getFat() { return fat; }
    public void setFat(double fat) { this.fat = fat; }

    // Méthode utilitaire
    public boolean isBaseFood() {
        return this.user == null;
    }
}