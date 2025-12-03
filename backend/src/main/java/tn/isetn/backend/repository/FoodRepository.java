package tn.isetn.backend.repository;

import tn.isetn.backend.entity.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface FoodRepository extends JpaRepository<Food, Long> {

    // Méthodes existantes
    List<Food> findByCategory(String category);
    List<Food> findByNameContainingIgnoreCase(String name);

    // Méthode pour le menu (aliments de base selon catégories)
    @Query("SELECT f FROM Food f WHERE f.category IN :categories AND f.user IS NULL")
    List<Food> findBaseFoodsByCategories(@Param("categories") List<String> categories);

    // Aliments personnels d'un utilisateur
    @Query("SELECT f FROM Food f WHERE f.user.id = :userId")
    List<Food> findByUserId(@Param("userId") Long userId);

    // Tous les aliments disponibles pour un user (base + personnels)
    @Query("SELECT f FROM Food f WHERE f.user IS NULL OR f.user.id = :userId")
    List<Food> findAllAvailableForUser(@Param("userId") Long userId);

    // Recherche dans aliments de base et personnels
    @Query("SELECT f FROM Food f WHERE (f.user IS NULL OR f.user.id = :userId) " +
            "AND LOWER(f.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Food> searchAvailableFoods(@Param("userId") Long userId, @Param("name") String name);

    @Query("SELECT f FROM Food f ORDER BY f.protein DESC")
    List<Food> findAllOrderByProteinDesc();

    @Query("SELECT f FROM Food f ORDER BY f.calories ASC")
    List<Food> findAllOrderByCaloriesAsc();
}