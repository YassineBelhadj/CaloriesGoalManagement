// src/components/Login.jsx
import React, { useState } from 'react';
import axios from 'axios';
import { useNavigate } from 'react-router-dom';
import './Auth.css';

function Login() {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');
  const navigate = useNavigate();

  const handleLogin = async (e) => {
    e.preventDefault();

    if (!username || !password) {
      setError('Veuillez remplir tous les champs');
      return;
    }

    try {
      const response = await axios.post('http://localhost:8090/api/auth/login', {
        username: username,
        password: password
      });

      localStorage.setItem('token', response.data.token);
      localStorage.setItem('user', JSON.stringify(response.data));

      alert('Connexion réussie!');
      navigate('/profile');

    } catch (err) {
      setError(err.response?.data?.message || 'Nom d\'utilisateur ou mot de passe incorrect');
    }
  };

  return (
    <div className="auth-container">
      <div className="auth-left">
        <div className="auth-content">
          <div className="auth-header">
            <div className="auth-icon">🏋️‍♂️</div>
            <h1 className="auth-title">FIT<span className="title-highlight">FORCE</span></h1>
            <p className="auth-subtitle">Connectez-vous pour transformer votre corps</p>
          </div>

          <form className="auth-form" onSubmit={handleLogin}>
            {error && <div className="error-message">{error}</div>}

            <div className="input-group">
              <label className="input-label">🏆 Nom d'utilisateur</label>
              <input
                type="text"
                className="auth-input"
                value={username}
                onChange={(e) => setUsername(e.target.value)}
                placeholder="Votre nom d'utilisateur"
                required
              />
            </div>

            <div className="input-group">
              <label className="input-label">🔒 Mot de passe</label>
              <input
                type="password"
                className="auth-input"
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                placeholder="Votre mot de passe"
                required
              />
            </div>

            <div className="form-options">
              <div className="remember-me">
                <input type="checkbox" id="remember" />
                <label htmlFor="remember" className="remember-label">
                  Se souvenir de moi
                </label>
              </div>
              <a href="#" className="forgot-link">Mot de passe oublié ?</a>
            </div>

            <button type="submit" className="auth-button auth-button-primary">
              💪 SE CONNECTER
            </button>

            <div className="auth-divider">
              <span>Nouveau chez FitForce ?</span>
            </div>

            <button
              type="button"
              className="auth-button auth-button-secondary"
              onClick={() => navigate('/register')}
            >
              🚀 CRÉER UN COMPTE
            </button>
          </form>

          <div className="auth-footer">
            <p>© 2024 FitForce - Votre transformation commence ici</p>
          </div>
        </div>
      </div>

      <div className="auth-right">
        <div className="auth-image-overlay">
          <h2 className="motivation-title">Votre Corps, Votre Temple</h2>
          <p className="motivation-subtitle">
            Rejoignez des milliers de personnes qui ont transformé leur vie grâce à une nutrition adaptée et un suivi personnalisé.
          </p>

          <div className="workout-icons">
            <div className="workout-icon">🏋️‍♀️</div>
            <div className="workout-icon">🥗</div>
            <div className="workout-icon">📊</div>
          </div>

          <div className="stats-container">
            <div className="stat-item">
              <div className="stat-number">95%</div>
              <div className="stat-label">Satisfaction</div>
            </div>
            <div className="stat-item">
              <div className="stat-number">50k+</div>
              <div className="stat-label">Utilisateurs</div>
            </div>
            <div className="stat-item">
              <div className="stat-number">24/7</div>
              <div className="stat-label">Support</div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

export default Login;