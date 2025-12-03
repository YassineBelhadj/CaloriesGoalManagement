package tn.isetn.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_profiles")
public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    // Informations personnelles
    private int age;
    private double weight;
    private double height;
    private String gender;
    private String activityLevel;
    private String goal;
    private int durationDays;

    // OBJECTIFS NUTRITIONNELS CALCULÉS ← IMPORTANT !
    private double dailyCalories;
    private double proteinGoal;   // en grammes
    private double carbsGoal;     // en grammes
    private double fatGoal;       // en grammes

    // Menu du jour (optionnel - si tu veux stocker dans UserProfile)
    @Column(columnDefinition = "JSON")
    private String breakfastFoods = "[]";

    @Column(columnDefinition = "JSON")
    private String lunchFoods = "[]";

    @Column(columnDefinition = "JSON")
    private String dinnerFoods = "[]";

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getActivityLevel() { return activityLevel; }
    public void setActivityLevel(String activityLevel) { this.activityLevel = activityLevel; }

    public String getGoal() { return goal; }
    public void setGoal(String goal) { this.goal = goal; }

    public int getDurationDays() { return durationDays; }
    public void setDurationDays(int durationDays) { this.durationDays = durationDays; }

    public double getDailyCalories() { return dailyCalories; }
    public void setDailyCalories(double dailyCalories) { this.dailyCalories = dailyCalories; }

    public double getProteinGoal() { return proteinGoal; }
    public void setProteinGoal(double proteinGoal) { this.proteinGoal = proteinGoal; }

    public double getCarbsGoal() { return carbsGoal; }
    public void setCarbsGoal(double carbsGoal) { this.carbsGoal = carbsGoal; }

    public double getFatGoal() { return fatGoal; }
    public void setFatGoal(double fatGoal) { this.fatGoal = fatGoal; }
}