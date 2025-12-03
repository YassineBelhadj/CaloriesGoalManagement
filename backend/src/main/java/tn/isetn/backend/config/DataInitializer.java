    package tn.isetn.backend.config;

    import tn.isetn.backend.entity.Food;
    import tn.isetn.backend.repository.FoodRepository;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.boot.CommandLineRunner;
    import org.springframework.stereotype.Component;

    @Component
    public class DataInitializer implements CommandLineRunner {

        @Autowired
        private FoodRepository foodRepository;

        @Override
        public void run(String... args) throws Exception {
            // Vérifier si des aliments existent déjà
            if (foodRepository.count() == 0) {
                // Aliments pour prise de masse (protéinés)
                foodRepository.save(new Food("Poulet (100g)", "PROTEIN", 165, 31, 0, 3.6));
                foodRepository.save(new Food("Steak (100g)", "PROTEIN", 250, 26, 0, 15));
                foodRepository.save(new Food("Œufs (×2)", "PROTEIN", 140, 12, 1, 10));
                foodRepository.save(new Food("Thon (100g)", "PROTEIN", 116, 25, 0, 0.8));
                foodRepository.save(new Food("Fromage blanc", "PROTEIN", 70, 12, 4, 0.5));

                // Aliments pour perte de graisse (faible calories)
                foodRepository.save(new Food("Salade verte", "VEGETABLE", 15, 1.4, 2.9, 0.2));
                foodRepository.save(new Food("Brocoli (100g)", "VEGETABLE", 34, 2.8, 7, 0.4));
                foodRepository.save(new Food("Pomme", "FRUIT", 52, 0.3, 14, 0.2));
                foodRepository.save(new Food("Poisson blanc (100g)", "PROTEIN", 110, 23, 0, 1.5));
                foodRepository.save(new Food("Yaourt nature", "DAIRY", 59, 10, 3.6, 0.4));

                // Glucides
                foodRepository.save(new Food("Riz brun (100g)", "CARB", 111, 2.6, 23, 0.9));
                foodRepository.save(new Food("Pâtes complètes (100g)", "CARB", 124, 5, 25, 0.6));
                foodRepository.save(new Food("Pain complet", "CARB", 247, 13, 41, 3.4));
                foodRepository.save(new Food("Pomme de terre (100g)", "CARB", 77, 2, 17, 0.1));
                foodRepository.save(new Food("Avoine (100g)", "CARB", 389, 17, 66, 7));

                System.out.println("✅ 15 aliments initialisés dans la base de données");
            }
        }
    }