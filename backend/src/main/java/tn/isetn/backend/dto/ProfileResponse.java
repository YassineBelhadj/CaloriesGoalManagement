package tn.isetn.backend.dto;

public class ProfileResponse {
    private String message;
    private double dailyCalories;
    private double proteinGoal;
    private double carbsGoal;
    private double fatGoal;
    private int durationDays;

    // Getters et Setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public double getDailyCalories() { return dailyCalories; }
    public void setDailyCalories(double dailyCalories) { this.dailyCalories = dailyCalories; }

    public double getProteinGoal() { return proteinGoal; }
    public void setProteinGoal(double proteinGoal) { this.proteinGoal = proteinGoal; }

    public double getCarbsGoal() { return carbsGoal; }
    public void setCarbsGoal(double carbsGoal) { this.carbsGoal = carbsGoal; }

    public double getFatGoal() { return fatGoal; }
    public void setFatGoal(double fatGoal) { this.fatGoal = fatGoal; }

    public int getDurationDays() { return durationDays; }
    public void setDurationDays(int durationDays) { this.durationDays = durationDays; }
}