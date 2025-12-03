// src/components/Profile.jsx - VERSION FINALE
import React, { useState } from 'react';
import axios from 'axios';
import { useNavigate } from 'react-router-dom';
import './Profile.css';

function Profile() {
    const navigate = useNavigate();
    const [form, setForm] = useState({
        age: '',
        weight: '',
        height: '',
        gender: 'MALE',
        activityLevel: 'MODERATE',
        goal: 'MUSCLE_GAIN',
        durationDays: 30
    });
    const [loading, setLoading] = useState(false);
    const [result, setResult] = useState(null);
    const [error, setError] = useState('');

    const updateField = (field, value) => {
        setForm({ ...form, [field]: value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setLoading(true);
        setError('');

        try {
            // Récupérer l'utilisateur connecté depuis localStorage
            const userStr = localStorage.getItem('user');
            if (!userStr) {
                setError('Vous devez être connecté');
                setLoading(false);
                return;
            }

            const user = JSON.parse(userStr);
            const username = user.username; // "yassine" ou autre

            // Convertir les strings en nombres
            const dataToSend = {
                age: parseInt(form.age) || 0,
                weight: parseFloat(form.weight) || 0,
                height: parseFloat(form.height) || 0,
                gender: form.gender,
                activityLevel: form.activityLevel,
                goal: form.goal,
                durationDays: parseInt(form.durationDays) || 30
            };

            console.log('📤 Données envoyées pour', username, ':', dataToSend);

            // ✅ UTILISER L'ENDPOINT AVEC USERNAME
            const response = await axios.post(
                `http://localhost:8090/api/profile/setup-with-user?username=${username}`,
                dataToSend
            );

            console.log('✅ Réponse API:', response.data);

            // Sauvegarder le profil dans localStorage
            localStorage.setItem('profile', JSON.stringify({
                ...dataToSend,
                dailyCalories: response.data.dailyCalories,
                proteinGoal: response.data.proteinGoal,
                carbsGoal: response.data.carbsGoal,
                fatGoal: response.data.fatGoal
            }));

            setResult(response.data);
            alert('🎉 Profil configuré avec succès!');

        } catch (err) {
            console.error('❌ Erreur API:', err);

            if (err.response) {
                setError(`Erreur serveur: ${err.response.data.message || err.response.status}`);
            } else if (err.request) {
                setError('Le serveur ne répond pas. Vérifiez votre connexion.');
            } else {
                setError(`Erreur: ${err.message}`);
            }
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="profile-container">
            <div className="profile-header">
                <h1>🏋️‍♂️ CONFIGURE TON PROFIL</h1>
                <p>Remplis ces informations pour obtenir ton plan personnalisé</p>
            </div>

            <div className="profile-content">
                <div className="profile-form-section">
                    <form onSubmit={handleSubmit} className="profile-form">
                        {error && <div className="error-message">{error}</div>}

                        <div className="form-grid">
                            <div className="form-group">
                                <label>👤 Âge</label>
                                <input
                                    type="number"
                                    value={form.age}
                                    onChange={(e) => updateField('age', e.target.value)}
                                    min="15"
                                    max="80"
                                    required
                                />
                            </div>

                            <div className="form-group">
                                <label>⚖️ Poids (kg)</label>
                                <input
                                    type="number"
                                    value={form.weight}
                                    onChange={(e) => updateField('weight', e.target.value)}
                                    min="40"
                                    max="200"
                                    step="0.1"
                                    required
                                />
                            </div>

                            <div className="form-group">
                                <label>📏 Taille (cm)</label>
                                <input
                                    type="number"
                                    value={form.height}
                                    onChange={(e) => updateField('height', e.target.value)}
                                    min="140"
                                    max="220"
                                    required
                                />
                            </div>

                            <div className="form-group">
                                <label>🚻 Genre</label>
                                <select
                                    value={form.gender}
                                    onChange={(e) => updateField('gender', e.target.value)}
                                >
                                    <option value="MALE">Homme</option>
                                    <option value="FEMALE">Femme</option>
                                </select>
                            </div>

                            <div className="form-group">
                                <label>🏃 Niveau d'activité</label>
                                <select
                                    value={form.activityLevel}
                                    onChange={(e) => updateField('activityLevel', e.target.value)}
                                >
                                    <option value="SEDENTARY">Sédentaire (peu ou pas d'exercice)</option>
                                    <option value="LIGHT">Légèrement actif (1-3 jours/semaine)</option>
                                    <option value="MODERATE">Modérément actif (3-5 jours/semaine)</option>
                                    <option value="ACTIVE">Très actif (6-7 jours/semaine)</option>
                                    <option value="VERY_ACTIVE">Extrêmement actif (sport professionnel)</option>
                                </select>
                            </div>

                            <div className="form-group">
                                <label>🎯 Objectif</label>
                                <select
                                    value={form.goal}
                                    onChange={(e) => updateField('goal', e.target.value)}
                                >
                                    <option value="MUSCLE_GAIN">💪 Prise de masse musculaire</option>
                                    <option value="FAT_LOSS">🔥 Perte de graisse</option>
                                    <option value="MAINTENANCE">⚖️ Maintien du poids</option>
                                </select>
                            </div>

                            <div className="form-group">
                                <label>📅 Durée du programme</label>
                                <div className="duration-options">
                                    {[30, 60, 90].map(days => (
                                        <button
                                            key={days}
                                            type="button"
                                            className={`duration-btn ${form.durationDays === days ? 'active' : ''}`}
                                            onClick={() => updateField('durationDays', days)}
                                        >
                                            {days} jours
                                        </button>
                                    ))}
                                </div>
                            </div>
                        </div>

                        <button type="submit" className="submit-btn" disabled={loading}>
                            {loading ? 'Calcul en cours...' : 'CALCULER MES OBJECTIFS 🚀'}
                        </button>
                    </form>
                </div>

                {result && (
                    <div className="results-section">
                        <div className="results-card">
                            <h2>🎯 TES OBJECTIFS QUOTIDIENS</h2>

                            <div className="calories-circle">
                                <div className="circle">
                                    <span className="calories-value">{Math.round(result.dailyCalories)}</span>
                                    <span className="calories-label">kcal/jour</span>
                                </div>
                            </div>

                            <div className="macros-grid">
                                <div className="macro-card protein">
                                    <h3>🥩 Protéines</h3>
                                    <p className="macro-value">{Math.round(result.proteinGoal)}g</p>
                                    <p className="macro-percentage">~30-40%</p>
                                </div>

                                <div className="macro-card carbs">
                                    <h3>🍚 Glucides</h3>
                                    <p className="macro-value">{Math.round(result.carbsGoal)}g</p>
                                    <p className="macro-percentage">~40-50%</p>
                                </div>

                                <div className="macro-card fat">
                                    <h3>🥑 Lipides</h3>
                                    <p className="macro-value">{Math.round(result.fatGoal)}g</p>
                                    <p className="macro-percentage">~20%</p>
                                </div>
                            </div>

                            <div className="duration-info">
                                <p>📊 Programme sur <strong>{result.durationDays} jours</strong></p>
                                <p>💪 Objectif: <strong>
                                    {form.goal === 'MUSCLE_GAIN' ? 'Prise de masse' :
                                     form.goal === 'FAT_LOSS' ? 'Perte de graisse' : 'Maintien'}
                                </strong></p>
                            </div>

                            <button
                                className="next-btn"
                                onClick={() => navigate('/menu-planner')}
                            >
                                📝 VOIR LES SUGGESTIONS D'ALIMENTS →
                            </button>
                        </div>
                    </div>
                )}
            </div>
        </div>
    );
}

export default Profile;