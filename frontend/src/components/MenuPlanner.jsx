import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { useNavigate } from 'react-router-dom';
import './MenuPlanner.css';

function MenuPlanner() {
    const navigate = useNavigate();

    // États
    const [loading, setLoading] = useState(true);
    const [suggestedFoods, setSuggestedFoods] = useState([]);
    const [menu, setMenu] = useState({
        breakfast: [],
        lunch: [],
        dinner: []
    });
    const [totals, setTotals] = useState({
        calories: 0,
        protein: 0,
        carbs: 0,
        fat: 0
    });
    const [userGoal, setUserGoal] = useState('MUSCLE_GAIN');
    const [userId, setUserId] = useState(null);
    const [error, setError] = useState('');

    // Charger les données au démarrage
    useEffect(() => {
        loadUserData();
    }, []);

    const loadUserData = async () => {
        try {
            setLoading(true);
            setError('');

            // Récupérer l'utilisateur depuis localStorage
            const userStr = localStorage.getItem('user');
            if (!userStr) {
                navigate('/login');
                return;
            }

            const user = JSON.parse(userStr);
            const currentUserId = user.id || 1;
            setUserId(currentUserId); // IMPORTANT : set userId avant loadSuggestedFoods

            // Récupérer le profil pour l'objectif
            const profileStr = localStorage.getItem('profile');
            const profile = profileStr ? JSON.parse(profileStr) : {};
            const goal = profile.goal || 'MUSCLE_GAIN';
            setUserGoal(goal);

            // Charger les aliments suggérés (MAINTENANT avec userId)
            await loadSuggestedFoods(goal);

            // Charger le menu existant
            await loadUserMenu(currentUserId);

        } catch (error) {
            console.error('Erreur:', error);
            setError('Erreur de chargement des données');
        } finally {
            setLoading(false);
        }
    };
   const loadSuggestedFoods = async (goal) => {
       try {
           // AJOUTE userId dans l'URL
           const response = await axios.get(
               `http://localhost:8090/api/menu/suggestions?userId=${userId}&goal=${goal}`
           );
           setSuggestedFoods(response.data);
       } catch (error) {
           console.error('Erreur chargement aliments:', error);
           setError('Impossible de charger les aliments suggérés');

           // Données mock pour test
           setSuggestedFoods([
               { id: 1, name: "Poulet (100g)", category: "PROTEIN", calories: 165, protein: 31, carbs: 0, fat: 3.6 },
               { id: 2, name: "Riz blanc (100g)", category: "CARB", calories: 130, protein: 2.7, carbs: 28, fat: 0.3 },
               { id: 3, name: "Œufs (×2)", category: "PROTEIN", calories: 140, protein: 12, carbs: 1, fat: 10 },
               { id: 4, name: "Pain complet", category: "CARB", calories: 247, protein: 13, carbs: 41, fat: 3.4 },
               { id: 5, name: "Salade verte", category: "VEGETABLE", calories: 15, protein: 1.4, carbs: 2.9, fat: 0.2 }
           ]);
       }
   };

    const loadUserMenu = async (userId) => {
        try {
            const response = await axios.get(
                `http://localhost:8090/api/menu?userId=${userId}`
            );
            const { breakfast, lunch, dinner, totals } = response.data;

            setMenu({
                breakfast: breakfast || [],
                lunch: lunch || [],
                dinner: dinner || []
            });

            setTotals(totals || {
                calories: 0,
                protein: 0,
                carbs: 0,
                fat: 0
            });

        } catch (error) {
            console.error('Erreur chargement menu:', error);
            // Si 404, c'est normal (menu pas encore créé)
            if (error.response?.status !== 404) {
                setError('Impossible de charger votre menu');
            }
        }
    };

    const addFoodToMeal = async (food, mealType) => {
        if (!userId) {
            setError('Utilisateur non connecté');
            return;
        }

        try {
            setError('');
            const response = await axios.post(
                `http://localhost:8090/api/menu/add?userId=${userId}&foodId=${food.id}&mealType=${mealType}`
            );

            const { breakfast, lunch, dinner, totals } = response.data;
            setMenu({ breakfast, lunch, dinner });
            setTotals(totals);

        } catch (error) {
            console.error('Erreur ajout aliment:', error);
            setError('Impossible d\'ajouter l\'aliment');
        }
    };

    const removeFoodFromMeal = async (foodId, mealType) => {
        if (!userId) return;

        try {
            setError('');
            const response = await axios.delete(
                `http://localhost:8090/api/menu/remove?userId=${userId}&foodId=${foodId}&mealType=${mealType}`
            );

            const { breakfast, lunch, dinner, totals } = response.data;
            setMenu({ breakfast, lunch, dinner });
            setTotals(totals);

        } catch (error) {
            console.error('Erreur suppression:', error);
            setError('Impossible de retirer l\'aliment');
        }
    };

    const getGoalText = (goal) => {
        switch (goal) {
            case 'MUSCLE_GAIN': return '💪 Prise de masse';
            case 'FAT_LOSS': return '🔥 Perte de graisse';
            case 'MAINTENANCE': return '⚖️ Maintien';
            default: return goal;
        }
    };

    if (loading) {
        return (
            <div className="menu-planner-container">
                <div className="loading-overlay">
                    <div className="loading-spinner"></div>
                    <p>Chargement de vos suggestions...</p>
                </div>
            </div>
        );
    }

    return (
        <div className="menu-planner-container">
            {/* Header */}
            <div className="menu-header">
                <h1>🍽️ CRÉE TON MENU QUOTIDIEN</h1>
                <p>Sélectionne tes aliments préférés pour chaque repas</p>
                <div className="goal-badge">
                    Objectif : <span>{getGoalText(userGoal)}</span>
                </div>
                <button
                    className="back-btn"
                    onClick={() => navigate('/profile')}
                >
                    ← Retour au profil
                </button>
            </div>

            {error && (
                <div className="error-message">
                    {error}
                </div>
            )}

            {/* Contenu principal - 2 colonnes */}
            <div className="menu-content">
                {/* Colonne gauche - Aliments disponibles */}
                <div className="foods-column">
                    <div className="section-card">
                        <div className="section-header">
                            <h2>📦 ALIMENTS DISPONIBLES</h2>
                            <p>Clique sur "Ajouter" pour l'ajouter à un repas</p>
                            <p className="foods-count">{suggestedFoods.length} aliments disponibles</p>
                        </div>

                        <div className="foods-list">
                            {suggestedFoods.length === 0 ? (
                                <div className="empty-state">
                                    <p>⚠️ Aucun aliment disponible</p>
                                    <small>Vérifiez votre connexion ou réessayez plus tard</small>
                                </div>
                            ) : (
                                suggestedFoods.map(food => (
                                    <div key={food.id} className="food-item">
                                        <div className="food-main">
                                            <h3>{food.name}</h3>
                                            <div className="food-category">{food.category}</div>
                                            <div className="food-macros">
                                                <span className="macro-calories">🔥 {food.calories} kcal</span>
                                                <span className="macro-protein">🥩 {food.protein}g</span>
                                                <span className="macro-carbs">🍚 {food.carbs}g</span>
                                                <span className="macro-fat">🥑 {food.fat}g</span>
                                            </div>
                                        </div>

                                        <div className="food-actions">
                                            <button
                                                className="add-btn breakfast"
                                                onClick={() => addFoodToMeal(food, 'breakfast')}
                                            >
                                                + Petit-déj
                                            </button>
                                            <button
                                                className="add-btn lunch"
                                                onClick={() => addFoodToMeal(food, 'lunch')}
                                            >
                                                + Déjeuner
                                            </button>
                                            <button
                                                className="add-btn dinner"
                                                onClick={() => addFoodToMeal(food, 'dinner')}
                                            >
                                                + Dîner
                                            </button>
                                        </div>
                                    </div>
                                ))
                            )}
                        </div>
                    </div>
                </div>

                {/* Colonne droite - Menu du jour */}
                <div className="menu-column">
                    <div className="section-card">
                        <div className="section-header">
                            <h2>📝 TON MENU DU JOUR</h2>
                            <p>Clique sur "×" pour retirer un aliment</p>
                        </div>

                        {/* Totaux nutritionnels */}
                        <div className="totals-card">
                            <h3>📊 TOTAUX NUTRITIONNELS</h3>
                            <div className="totals-grid">
                                <div className="total-item calories">
                                    <div className="total-icon">🔥</div>
                                    <div className="total-content">
                                        <span className="total-label">Calories</span>
                                        <span className="total-value">{totals.calories} kcal</span>
                                    </div>
                                </div>
                                <div className="total-item protein">
                                    <div className="total-icon">🥩</div>
                                    <div className="total-content">
                                        <span className="total-label">Protéines</span>
                                        <span className="total-value">{totals.protein}g</span>
                                    </div>
                                </div>
                                <div className="total-item carbs">
                                    <div className="total-icon">🍚</div>
                                    <div className="total-content">
                                        <span className="total-label">Glucides</span>
                                        <span className="total-value">{totals.carbs}g</span>
                                    </div>
                                </div>
                                <div className="total-item fat">
                                    <div className="total-icon">🥑</div>
                                    <div className="total-content">
                                        <span className="total-label">Lipides</span>
                                        <span className="total-value">{totals.fat}g</span>
                                    </div>
                                </div>
                            </div>
                        </div>

                        {/* Repas - Petit-déjeuner */}
                        <div className="meal-section">
                            <div className="meal-header">
                                <h3>🍳 PETIT-DÉJEUNER</h3>
                                <span className="meal-count">{menu.breakfast.length} aliment(s)</span>
                            </div>
                            {menu.breakfast.length === 0 ? (
                                <div className="empty-meal">
                                    <p>Aucun aliment ajouté</p>
                                    <small>Clique sur "+ Petit-déj" dans la colonne de gauche</small>
                                </div>
                            ) : (
                                <div className="meal-items">
                                    {menu.breakfast.map(food => (
                                        <div key={food.id} className="meal-item">
                                            <div className="meal-item-info">
                                                <span className="item-name">{food.name}</span>
                                                <span className="item-calories">{food.calories} kcal</span>
                                            </div>
                                            <button
                                                className="remove-btn"
                                                onClick={() => removeFoodFromMeal(food.id, 'breakfast')}
                                                title="Retirer"
                                            >
                                                ×
                                            </button>
                                        </div>
                                    ))}
                                </div>
                            )}
                        </div>

                        {/* Repas - Déjeuner */}
                        <div className="meal-section">
                            <div className="meal-header">
                                <h3>🍽️ DÉJEUNER</h3>
                                <span className="meal-count">{menu.lunch.length} aliment(s)</span>
                            </div>
                            {menu.lunch.length === 0 ? (
                                <div className="empty-meal">
                                    <p>Aucun aliment ajouté</p>
                                    <small>Clique sur "+ Déjeuner" dans la colonne de gauche</small>
                                </div>
                            ) : (
                                <div className="meal-items">
                                    {menu.lunch.map(food => (
                                        <div key={food.id} className="meal-item">
                                            <div className="meal-item-info">
                                                <span className="item-name">{food.name}</span>
                                                <span className="item-calories">{food.calories} kcal</span>
                                            </div>
                                            <button
                                                className="remove-btn"
                                                onClick={() => removeFoodFromMeal(food.id, 'lunch')}
                                                title="Retirer"
                                            >
                                                ×
                                            </button>
                                        </div>
                                    ))}
                                </div>
                            )}
                        </div>

                        {/* Repas - Dîner */}
                        <div className="meal-section">
                            <div className="meal-header">
                                <h3>🌙 DÎNER</h3>
                                <span className="meal-count">{menu.dinner.length} aliment(s)</span>
                            </div>
                            {menu.dinner.length === 0 ? (
                                <div className="empty-meal">
                                    <p>Aucun aliment ajouté</p>
                                    <small>Clique sur "+ Dîner" dans la colonne de gauche</small>
                                </div>
                            ) : (
                                <div className="meal-items">
                                    {menu.dinner.map(food => (
                                        <div key={food.id} className="meal-item">
                                            <div className="meal-item-info">
                                                <span className="item-name">{food.name}</span>
                                                <span className="item-calories">{food.calories} kcal</span>
                                            </div>
                                            <button
                                                className="remove-btn"
                                                onClick={() => removeFoodFromMeal(food.id, 'dinner')}
                                                title="Retirer"
                                            >
                                                ×
                                            </button>
                                        </div>
                                    ))}
                                </div>
                            )}
                        </div>

                        <div className="menu-actions">
                            <button
                                className="save-btn"
                                onClick={() => alert('Menu sauvegardé avec succès!')}
                            >
                                💾 Sauvegarder mon menu
                            </button>
                            <button
                                className="clear-btn"
                                onClick={() => {
                                    if (window.confirm('Vider tout votre menu ?')) {
                                        // Pour vider, il faudrait supprimer tous les items un par un
                                        // Ou créer un endpoint /api/menu/clear?userId=1
                                        alert('Fonctionnalité à implémenter');
                                    }
                                }}
                            >
                                🗑️ Vider le menu
                            </button>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    );
}

export default MenuPlanner;