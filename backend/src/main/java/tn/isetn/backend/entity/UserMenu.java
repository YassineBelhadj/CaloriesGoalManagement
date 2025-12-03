package tn.isetn.backend.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "user_menus")
public class UserMenu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Long userId;

    // Listes des IDs des aliments pour chaque repas
    @ElementCollection
    @CollectionTable(name = "menu_breakfast_items", joinColumns = @JoinColumn(name = "menu_id"))
    @Column(name = "food_id")
    private List<Long> breakfastFoodIds = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "menu_lunch_items", joinColumns = @JoinColumn(name = "menu_id"))
    @Column(name = "food_id")
    private List<Long> lunchFoodIds = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "menu_dinner_items", joinColumns = @JoinColumn(name = "menu_id"))
    @Column(name = "food_id")
    private List<Long> dinnerFoodIds = new ArrayList<>();

    // Constructeurs
    public UserMenu() {}

    public UserMenu(Long userId) {
        this.userId = userId;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public List<Long> getBreakfastFoodIds() { return breakfastFoodIds; }
    public void setBreakfastFoodIds(List<Long> breakfastFoodIds) { this.breakfastFoodIds = breakfastFoodIds; }

    public List<Long> getLunchFoodIds() { return lunchFoodIds; }
    public void setLunchFoodIds(List<Long> lunchFoodIds) { this.lunchFoodIds = lunchFoodIds; }

    public List<Long> getDinnerFoodIds() { return dinnerFoodIds; }
    public void setDinnerFoodIds(List<Long> dinnerFoodIds) { this.dinnerFoodIds = dinnerFoodIds; }

    // Méthodes utilitaires
    public void addFoodToBreakfast(Long foodId) {
        if (!breakfastFoodIds.contains(foodId)) {
            breakfastFoodIds.add(foodId);
        }
    }

    public void addFoodToLunch(Long foodId) {
        if (!lunchFoodIds.contains(foodId)) {
            lunchFoodIds.add(foodId);
        }
    }

    public void addFoodToDinner(Long foodId) {
        if (!dinnerFoodIds.contains(foodId)) {
            dinnerFoodIds.add(foodId);
        }
    }

    public void removeFoodFromBreakfast(Long foodId) {
        breakfastFoodIds.remove(foodId);
    }

    public void removeFoodFromLunch(Long foodId) {
        lunchFoodIds.remove(foodId);
    }

    public void removeFoodFromDinner(Long foodId) {
        dinnerFoodIds.remove(foodId);
    }
}