import React from 'react';

const SectionCard = ({ title, icon, children, footer, className = "" }) => {
  return (
    <div className={`card ${className}`} style={{ height: '100%', display: 'flex', flexDirection: 'column' }}>
      {title && (
        <div style={{ 
          display: 'flex', 
          justifyContent: 'space-between', 
          alignItems: 'center', 
          marginBottom: '1.5rem', 
          borderBottom: '1px solid #f1f5f9', 
          paddingBottom: '1rem' 
        }}>
          <h3 style={{ margin: 0, border: 'none', padding: 0, fontSize: '1.15rem', fontWeight: 700, color: 'var(--primary-color)' }}>
            {icon && <span style={{ 
              marginRight: '0.75rem', 
              backgroundColor: '#f1f5f9', 
              padding: '6px', 
              borderRadius: '8px',
              fontSize: '1.1rem'
            }}>{icon}</span>}
            {title}
          </h3>
        </div>
      )}
      <div className="section-content" style={{ flexGrow: 1 }}>
        {children}
      </div>
      {footer && (
        <div style={{ 
          marginTop: '1.5rem', 
          paddingTop: '1rem', 
          borderTop: '1px solid #f1f5f9',
          display: 'flex',
          justifyContent: 'flex-end',
          gap: '0.75rem'
        }}>
          {footer}
        </div>
      )}
    </div>
  );
};

export default SectionCard;
