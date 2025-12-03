// src/components/Register.jsx
import React, { useState } from 'react';
import axios from 'axios';
import { useNavigate } from 'react-router-dom';
import './Auth.css';

function Register() {
  const [form, setForm] = useState({
    username: '',
    password: '',
    confirmPassword: ''
  });
  const [error, setError] = useState('');
  const navigate = useNavigate();

  const updateField = (field, value) => {
    setForm({ ...form, [field]: value });
  };

  const handleRegister = async (e) => {
    e.preventDefault();

    // Validation
    if (form.password !== form.confirmPassword) {
      setError('Les mots de passe ne correspondent pas');
      return;
    }

    if (form.password.length < 6) {
      setError('Le mot de passe doit faire au moins 6 caractères');
      return;
    }

    if (form.username.length < 3) {
      setError('Le nom d\'utilisateur doit faire au moins 3 caractères');
      return;
    }

    try {
      const response = await axios.post('http://localhost:8090/api/auth/register', {
        username: form.username,
        password: form.password
      });

      localStorage.setItem('token', response.data.token);
      localStorage.setItem('user', JSON.stringify(response.data));

      alert('Compte créé avec succès!');
      navigate('/profile');

    } catch (err) {
      setError(err.response?.data?.message || 'Erreur lors de l\'inscription');
    }
  };

  return (
    <div className="auth-container">
      <div className="auth-left">
        <div className="auth-content">
          <div className="auth-header">
            <div className="auth-icon">💪</div>
            <h1 className="auth-title">REJOINS <span className="title-highlight">FITFORCE</span></h1>
            <p className="auth-subtitle">Commence ta transformation dès aujourd'hui</p>
          </div>

          <form className="auth-form" onSubmit={handleRegister}>
            {error && <div className="error-message">{error}</div>}

            <div className="input-group">
              <label className="input-label">👤 Nom d'utilisateur *</label>
              <input
                type="text"
                className="auth-input"
                value={form.username}
                onChange={(e) => updateField('username', e.target.value)}
                placeholder="Choisis ton nom de guerrier"
                required
              />
              <small className="password-hint">Minimum 3 caractères</small>
            </div>

            <div className="input-group">
              <label className="input-label">🔐 Mot de passe *</label>
              <input
                type="password"
                className="auth-input"
                value={form.password}
                onChange={(e) => updateField('password', e.target.value)}
                placeholder="Ton mot de passe secret"
                required
              />
              <small className="password-hint">Minimum 6 caractères - Sois fort!</small>
            </div>

            <div className="input-group">
              <label className="input-label">✅ Confirmer le mot de passe *</label>
              <input
                type="password"
                className="auth-input"
                value={form.confirmPassword}
                onChange={(e) => updateField('confirmPassword', e.target.value)}
                placeholder="Encore une fois pour être sûr"
                required
              />
            </div>

            <div className="terms-group">
              <input type="checkbox" id="terms" required />
              <label htmlFor="terms" className="terms-label">
                Je m'engage à donner le meilleur de moi-même pour atteindre mes objectifs
              </label>
            </div>

            <button type="submit" className="auth-button auth-button-primary">
              🚀 COMMENCER MA TRANSFORMATION
            </button>

            <div className="auth-divider">
              <span>Déjà un guerrier FitForce ?</span>
            </div>

            <button
              type="button"
              className="auth-button auth-button-secondary"
              onClick={() => navigate('/login')}
            >
              💪 SE CONNECTER
            </button>
          </form>
        </div>
      </div>

      <div className="auth-right">
        <div className="auth-image-overlay">
          <h2 className="motivation-title">Transforme-toi</h2>
          <p className="motivation-subtitle">
            Ceux qui réussissent ne sont pas différents, ils ont juste décidé de commencer.
            Ton parcours vers une meilleure version de toi-même commence ici.
          </p>

          <div className="workout-icons">
            <div className="workout-icon">🔥</div>
            <div className="workout-icon">⚡</div>
            <div className="workout-icon">🌟</div>
          </div>

          <div className="stats-container">
            <div className="stat-item">
              <div className="stat-number">30</div>
              <div className="stat-label">Jours pour voir les résultats</div>
            </div>
            <div className="stat-item">
              <div className="stat-number">100%</div>
              <div className="stat-label">Personnalisé</div>
            </div>
            <div className="stat-item">
              <div className="stat-number">0</div>
              <div className="stat-label">Excuses acceptées</div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

export default Register;