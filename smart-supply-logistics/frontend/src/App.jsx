import React, { useState } from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import AppLayout from './layout/AppLayout';
import DashboardPage from './pages/DashboardPage';
import ProductsPage from './pages/ProductsPage';
import StocksPage from './pages/StocksPage';
import OrdersPage from './pages/OrdersPage';
import OrderProcessPage from './pages/OrderProcessPage';
import ShipmentsPage from './pages/ShipmentsPage';
import LoginPage from './pages/LoginPage';
import AuditLogsPage from './pages/AuditLogsPage';

function App() {
  const [user, setUser] = useState(() => {
    const saved = localStorage.getItem('currentUser');
    return saved ? JSON.parse(saved) : null;
  });

  const handleLogin = (userData) => {
    setUser(userData);
  };

  const handleLogout = () => {
    localStorage.removeItem('currentUser');
    setUser(null);
  };

  if (!user) {
    return (
      <Router>
        <Routes>
          <Route path="*" element={<LoginPage onLogin={handleLogin} />} />
        </Routes>
      </Router>
    );
  }

  return (
    <Router>
      <AppLayout user={user} onLogout={handleLogout}>
        <Routes>
          <Route path="/" element={<DashboardPage />} />
          <Route path="/products" element={<ProductsPage />} />
          <Route path="/stocks" element={<StocksPage />} />
          <Route path="/orders" element={<OrdersPage />} />
          <Route path="/order-process" element={<OrderProcessPage />} />
          <Route path="/shipments" element={<ShipmentsPage />} />
          <Route path="/audit-logs" element={<AuditLogsPage />} />
        </Routes>
      </AppLayout>
    </Router>
  );
}

export default App;
