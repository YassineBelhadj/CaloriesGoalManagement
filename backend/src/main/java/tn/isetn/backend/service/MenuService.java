package tn.isetn.backend.service;

import tn.isetn.backend.entity.Food;
import tn.isetn.backend.entity.User;
import tn.isetn.backend.entity.UserMenu;
import tn.isetn.backend.repository.FoodRepository;
import tn.isetn.backend.repository.UserMenuRepository;
import tn.isetn.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class MenuService {

    @Autowired
    private UserMenuRepository userMenuRepository;

    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Food> getSuggestedFoods(Long userId, String goal) {
        List<String> categories = getCategoriesByGoal(goal);
        List<Food> baseFoods = foodRepository.findBaseFoodsByCategories(categories);
        List<Food> userFoods = foodRepository.findByUserId(userId);

        List<Food> allFoods = new ArrayList<>(baseFoods);
        allFoods.addAll(userFoods);
        return allFoods;
    }

    public Map<String, Object> addFoodToMenu(Long userId, Long foodId, String mealType) {
        try {
            System.out.println("DEBUG: userId=" + userId + ", foodId=" + foodId + ", mealType=" + mealType);

            UserMenu menu = userMenuRepository.findByUserId(userId).orElse(new UserMenu(userId));

            if (!foodRepository.existsById(foodId)) {
                throw new RuntimeException("Aliment non trouvé");
            }

            switch (mealType.toUpperCase()) {
                case "BREAKFAST":
                    menu.addFoodToBreakfast(foodId);
                    break;
                case "LUNCH":
                    menu.addFoodToLunch(foodId);
                    break;
                case "DINNER":
                    menu.addFoodToDinner(foodId);
                    break;
            }

            userMenuRepository.save(menu);
            return getMenuWithDetails(userId);

        } catch (Exception e) {
            System.out.println("ERREUR: " + e.getMessage());
            throw new RuntimeException("Erreur: " + e.getMessage());
        }
    }

    public Map<String, Object> removeFoodFromMenu(Long userId, Long foodId, String mealType) {
        UserMenu menu = userMenuRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("Menu non trouvé"));

        switch (mealType.toUpperCase()) {
            case "BREAKFAST":
                menu.removeFoodFromBreakfast(foodId);
                break;
            case "LUNCH":
                menu.removeFoodFromLunch(foodId);
                break;
            case "DINNER":
                menu.removeFoodFromDinner(foodId);
                break;
        }

        userMenuRepository.save(menu);
        return getMenuWithDetails(userId);
    }

    public Map<String, Object> getMenuWithDetails(Long userId) {
        UserMenu menu = userMenuRepository.findByUserId(userId).orElse(new UserMenu(userId));

        List<Food> breakfastFoods = foodRepository.findAllById(menu.getBreakfastFoodIds());
        List<Food> lunchFoods = foodRepository.findAllById(menu.getLunchFoodIds());
        List<Food> dinnerFoods = foodRepository.findAllById(menu.getDinnerFoodIds());

        Map<String, Double> totals = calculateTotals(breakfastFoods, lunchFoods, dinnerFoods);

        Map<String, Object> response = new HashMap<>();
        response.put("breakfast", breakfastFoods);
        response.put("lunch", lunchFoods);
        response.put("dinner", dinnerFoods);
        response.put("totals", totals);

        return response;
    }

    private List<String> getCategoriesByGoal(String goal) {
        switch (goal.toUpperCase()) {
            case "MUSCLE_GAIN":
                return Arrays.asList("PROTEIN", "CARB");
            case "FAT_LOSS":
                return Arrays.asList("VEGETABLE", "PROTEIN", "FRUIT");
            default:
                return Arrays.asList("PROTEIN", "CARB", "VEGETABLE");
        }
    }

    private Map<String, Double> calculateTotals(List<Food> breakfast, List<Food> lunch, List<Food> dinner) {
        double totalCalories = 0;
        double totalProtein = 0;
        double totalCarbs = 0;
        double totalFat = 0;

        for (Food food : breakfast) {
            totalCalories += food.getCalories();
            totalProtein += food.getProtein();
            totalCarbs += food.getCarbs();
            totalFat += food.getFat();
        }

        for (Food food : lunch) {
            totalCalories += food.getCalories();
            totalProtein += food.getProtein();
            totalCarbs += food.getCarbs();
            totalFat += food.getFat();
        }

        for (Food food : dinner) {
            totalCalories += food.getCalories();
            totalProtein += food.getProtein();
            totalCarbs += food.getCarbs();
            totalFat += food.getFat();
        }

        Map<String, Double> totals = new HashMap<>();
        totals.put("calories", Math.round(totalCalories * 100.0) / 100.0);
        totals.put("protein", Math.round(totalProtein * 100.0) / 100.0);
        totals.put("carbs", Math.round(totalCarbs * 100.0) / 100.0);
        totals.put("fat", Math.round(totalFat * 100.0) / 100.0);

        return totals;
    }
}