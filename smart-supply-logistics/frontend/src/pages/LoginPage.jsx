import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import apiClient from '../api/apiClient';
import AlertMessage from '../components/AlertMessage';
import './LoginPage.css';

const DEMO_USERS = [
  { label: 'Admin', email: 'admin@smart.com', pass: '123456' },
  { label: 'Müşteri', email: 'customer@smart.com', pass: '123456' },
  { label: 'Depo', email: 'warehouse@smart.com', pass: '123456' },
  { label: 'Kurye', email: 'courier@smart.com', pass: '123456' },
  { label: 'Satın Alma', email: 'procurement@smart.com', pass: '123456' }
];

const LoginPage = ({ onLogin }) => {
  const navigate = useNavigate();
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [loading, setLoading] = useState(false);
  const [alert, setAlert] = useState(null);

  const handleLogin = async (e) => {
    if (e) e.preventDefault();
    setLoading(true);
    setAlert(null);

    try {
      const response = await apiClient.post('/auth/login', { email, password });
      const user = response.data;
      localStorage.setItem('currentUser', JSON.stringify(user));
      onLogin(user);
      navigate('/');
    } catch (error) {
      setAlert({
        type: 'error',
        message: error.response?.data?.message || 'Giriş yapılamadı. E-posta veya şifre hatalı olabilir.'
      });
    } finally {
      setLoading(false);
    }
  };

  const autofillAndLogin = (u) => {
    setEmail(u.email);
    setPassword(u.pass);
    // setTimeout to allow state update before submitting
    setTimeout(() => {
        document.getElementById("loginForm").requestSubmit();
    }, 100);
  };

  return (
    <div className="login-container">
      <div className="login-card">
        <div className="login-header">
          <div className="login-logo">SS</div>
          <h1 className="login-title">Tedarik ve Lojistik Sistemi</h1>
        </div>

        {alert && <AlertMessage type={alert.type} message={alert.message} />}

        <form id="loginForm" className="login-form" onSubmit={handleLogin}>
          <div className="form-group">
            <label>E-posta Adresi</label>
            <input 
              type="email" 
              value={email} 
              onChange={e => setEmail(e.target.value)} 
              placeholder="E-posta"
              required 
            />
          </div>
          <div className="form-group">
            <label>Şifre</label>
            <input 
              type="password" 
              value={password} 
              onChange={e => setPassword(e.target.value)} 
              placeholder="Şifre"
              required 
            />
          </div>
          <button type="submit" className="login-btn" disabled={loading}>
            {loading ? 'Giriş Yapılıyor...' : 'Giriş Yap'}
          </button>
        </form>

        <div className="login-demo-users">
          <h4>Demo Hesapları (Tek Tıkla Giriş)</h4>
          <div className="demo-user-grid">
            {DEMO_USERS.map((u, i) => (
              <button key={i} className="demo-user-btn" onClick={() => autofillAndLogin(u)}>
                <strong>{u.label}</strong>
                {u.email}
              </button>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
};

export default LoginPage;
