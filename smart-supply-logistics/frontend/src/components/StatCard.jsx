import React from 'react';

const StatCard = ({ title, value, icon, trend, color = 'var(--accent-color)' }) => {
  return (
    <div className="card" style={{ 
      padding: '1.5rem', 
      marginBottom: 0, 
      position: 'relative', 
      overflow: 'hidden',
      transition: 'all 0.3s ease',
      border: '1px solid #e2e8f0'
    }}>
      <div style={{ 
        position: 'absolute', 
        top: 0, 
        left: 0, 
        width: '4px', 
        height: '100%', 
        backgroundColor: color 
      }}></div>
      
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
        <div>
          <p style={{ margin: 0, fontSize: '0.8rem', fontWeight: 700, color: 'var(--text-muted)', textTransform: 'uppercase', letterSpacing: '0.5px', marginBottom: '0.5rem' }}>
            {title}
          </p>
          <h3 style={{ margin: 0, fontSize: '1.75rem', fontWeight: 800, border: 'none', padding: 0, color: 'var(--primary-color)' }}>
            {value}
          </h3>
        </div>
        <div style={{ 
          backgroundColor: `${color}15`, 
          color: color, 
          width: '52px', 
          height: '52px', 
          borderRadius: '14px',
          fontSize: '1.5rem',
          display: 'flex',
          alignItems: 'center',
          justifyContent: 'center',
          boxShadow: `0 4px 10px ${color}20`
        }}>
          {icon}
        </div>
      </div>
      {trend && (
        <div style={{ marginTop: '1.25rem', display: 'flex', alignItems: 'center', gap: '6px' }}>
          <span style={{ 
            fontSize: '0.75rem', 
            fontWeight: 700, 
            padding: '2px 8px', 
            borderRadius: '6px',
            backgroundColor: trend.startsWith('+') ? '#dcfce7' : '#fee2e2',
            color: trend.startsWith('+') ? '#15803d' : '#b91c1c'
          }}>
            {trend}
          </span> 
          <span style={{ fontSize: '0.75rem', color: 'var(--text-muted)', fontWeight: 500 }}>geçen aya göre</span>
        </div>
      )}
    </div>
  );
};

export default StatCard;
