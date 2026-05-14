import React from 'react';

const PageHeader = ({ title, subtitle, icon }) => {
  return (
    <div style={{ 
      marginBottom: '2.5rem', 
      display: 'flex', 
      alignItems: 'center', 
      gap: '1.25rem',
      backgroundColor: 'white',
      padding: '1.5rem 2rem',
      borderRadius: 'var(--radius-xl)',
      boxShadow: 'var(--card-shadow)',
      border: '1px solid #e2e8f0'
    }}>
      {icon && (
        <div style={{ 
          fontSize: '2rem', 
          backgroundColor: '#f1f5f9', 
          width: '64px', 
          height: '64px', 
          borderRadius: '16px', 
          display: 'flex', 
          alignItems: 'center', 
          justifyContent: 'center',
          boxShadow: 'inset 0 2px 4px rgba(0,0,0,0.05)'
        }}>
          {icon}
        </div>
      )}
      <div>
        <h2 style={{ margin: 0, fontSize: '1.75rem', fontWeight: 800, color: 'var(--primary-color)', letterSpacing: '-0.025em' }}>{title}</h2>
        {subtitle && <p style={{ margin: '0.25rem 0 0 0', color: 'var(--text-muted)', fontSize: '1rem', fontWeight: 500 }}>{subtitle}</p>}
      </div>
    </div>
  );
};

export default PageHeader;
