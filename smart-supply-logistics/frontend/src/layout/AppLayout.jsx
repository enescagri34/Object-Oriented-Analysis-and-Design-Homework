import React from 'react';
import { NavLink } from 'react-router-dom';

const AppLayout = ({ children, user, onLogout }) => {
  const role = user?.role || 'GUEST';
  return (
    <div className="app-container">
      <aside className="sidebar">
        <div style={{ 
          display: 'flex', 
          alignItems: 'center', 
          gap: '0.75rem', 
          marginBottom: '2.5rem', 
          padding: '0.5rem 0.75rem',
          background: 'rgba(255,255,255,0.05)',
          borderRadius: '12px'
        }}>
          <div style={{ 
            backgroundColor: 'var(--accent-color)', 
            width: '40px', 
            height: '40px', 
            borderRadius: '10px', 
            display: 'flex', 
            alignItems: 'center', 
            justifyContent: 'center',
            fontSize: '1.1rem',
            fontWeight: 800,
            color: 'white',
            boxShadow: '0 4px 12px rgba(59, 130, 246, 0.4)'
          }}>
            SS
          </div>
          <div>
            <h2 style={{ margin: 0, border: 'none', padding: 0, fontSize: '1rem', letterSpacing: '0.5px' }}>Smart Supply</h2>
            <p style={{ margin: 0, fontSize: '0.65rem', color: '#64748b', textTransform: 'uppercase', fontWeight: 700 }}>Lojistik Yönetimi</p>
          </div>
        </div>
        
        <nav style={{ flexGrow: 1 }}>
          <p style={{ color: '#475569', fontSize: '0.7rem', fontWeight: 700, textTransform: 'uppercase', marginBottom: '1rem', paddingLeft: '1rem', letterSpacing: '1px' }}>Menu</p>
          <ul>
            <li>
              <NavLink to="/" end className={({ isActive }) => isActive ? 'active' : ''}>
                Genel Bakış
              </NavLink>
            </li>
            {['ADMIN', 'CUSTOMER', 'WAREHOUSE_STAFF', 'PROCUREMENT'].includes(role) && (
              <li>
                <NavLink to="/products" className={({ isActive }) => isActive ? 'active' : ''}>
                  Ürünler
                </NavLink>
              </li>
            )}
            {['ADMIN', 'WAREHOUSE_STAFF', 'PROCUREMENT'].includes(role) && (
              <li>
                <NavLink to="/stocks" className={({ isActive }) => isActive ? 'active' : ''}>
                  Stoklar
                </NavLink>
              </li>
            )}
            {['ADMIN', 'CUSTOMER', 'WAREHOUSE_STAFF', 'COURIER'].includes(role) && (
              <li>
                <NavLink to="/orders" className={({ isActive }) => isActive ? 'active' : ''}>
                  Siparişler
                </NavLink>
              </li>
            )}
            {['ADMIN', 'CUSTOMER'].includes(role) && (
              <li>
                <NavLink to="/order-process" className={({ isActive }) => isActive ? 'active' : ''}>
                  Hızlı Sipariş
                </NavLink>
              </li>
            )}
            {['ADMIN', 'COURIER'].includes(role) && (
              <li>
                <NavLink to="/shipments" className={({ isActive }) => isActive ? 'active' : ''}>
                  Kargo İşlemleri
                </NavLink>
              </li>
            )}
            {['ADMIN'].includes(role) && (
              <li>
                <NavLink to="/audit-logs" className={({ isActive }) => isActive ? 'active' : ''}>
                  Sistem Kayıtları
                </NavLink>
              </li>
            )}
          </ul>
        </nav>

        <div style={{ 
          marginTop: 'auto', 
          padding: '1.25rem', 
          backgroundColor: 'rgba(255,255,255,0.03)', 
          borderRadius: '16px', 
          fontSize: '0.75rem', 
          color: '#64748b',
          border: '1px solid rgba(255,255,255,0.05)'
        }}>
          <p style={{ margin: '0 0 6px 0', fontWeight: 700, color: '#94a3b8' }}>Smart Supply Logistics</p>
          <p style={{ margin: 0, lineHeight: '1.4' }}>Tedarik ve Lojistik Yönetim Sistemi v2.0</p>
        </div>
      </aside>

      <div style={{ flexGrow: 1, display: 'flex', flexDirection: 'column', height: '100vh', overflow: 'hidden' }}>
        <header style={{ 
          height: '70px', 
          backgroundColor: 'white', 
          borderBottom: '1px solid #e2e8f0', 
          display: 'flex', 
          alignItems: 'center', 
          padding: '0 2.5rem',
          justifyContent: 'space-between',
          flexShrink: 0,
          zIndex: 10
        }}>
          <div>
            <h1 style={{ margin: 0, fontSize: '1.25rem', fontWeight: 700, color: 'var(--primary-color)' }}>Smart Supply Logistics</h1>
            <p style={{ margin: 0, fontSize: '0.8rem', color: 'var(--text-muted)' }}>Tedarik ve Lojistik Yönetim Sistemi</p>
          </div>
          <div style={{ display: 'flex', alignItems: 'center', gap: '1.25rem' }}>
            <div style={{ textAlign: 'right' }}>
              <p style={{ margin: 0, fontSize: '0.875rem', fontWeight: 700 }}>{user?.fullName}</p>
              <p style={{ margin: 0, fontSize: '0.75rem', color: 'var(--success-color)', fontWeight: 600 }}>● {user?.role}</p>
            </div>
            <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
              <div style={{ 
                width: '42px', 
                height: '42px', 
                borderRadius: '12px', 
                backgroundColor: '#f1f5f9', 
                color: 'var(--primary-color)',
                display: 'flex', 
                alignItems: 'center', 
                justifyContent: 'center', 
                fontWeight: 800,
                fontSize: '0.9rem',
                border: '2px solid #e2e8f0'
              }}>
                {user?.fullName?.substring(0, 2).toUpperCase() || 'US'}
              </div>
              <button 
                onClick={onLogout}
                style={{
                  background: 'none',
                  border: '1px solid var(--border-color)',
                  borderRadius: '8px',
                  padding: '0.5rem',
                  cursor: 'pointer',
                  color: 'var(--danger-color)',
                  fontSize: '0.8rem',
                  fontWeight: 'bold',
                  marginLeft: '0.5rem'
                }}
              >
                Çıkış
              </button>
            </div>
          </div>
        </header>
        
        <main className="main-content" style={{ backgroundColor: 'var(--bg-main)' }}>
          <div className="animate-fade-in">
            {children}
          </div>
        </main>
      </div>
    </div>
  );
};

export default AppLayout;
