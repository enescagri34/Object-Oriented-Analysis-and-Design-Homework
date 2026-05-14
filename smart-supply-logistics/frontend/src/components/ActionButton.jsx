import React from 'react';

const ActionButton = ({ 
  onClick, 
  children, 
  type = 'button', 
  variant = 'primary', 
  icon, 
  loading = false, 
  disabled = false,
  fullWidth = false,
  style = {}
}) => {
  const getVariantClass = () => {
    switch (variant) {
      case 'primary': return 'btn-primary';
      case 'secondary': return 'btn-secondary';
      case 'danger': return 'btn-danger';
      case 'success': return 'btn-primary'; // Using primary but could define btn-success
      default: return 'btn-primary';
    }
  };

  const buttonStyle = {
    ...style,
    width: fullWidth ? '100%' : 'auto',
    opacity: (disabled || loading) ? 0.7 : 1,
    cursor: (disabled || loading) ? 'not-allowed' : 'pointer'
  };

  return (
    <button 
      type={type}
      className={`btn ${getVariantClass()}`}
      onClick={onClick}
      disabled={disabled || loading}
      style={buttonStyle}
    >
      {loading ? (
        <span style={{ display: 'flex', alignItems: 'center', gap: '8px' }}>
          <div className="spinner" style={{ 
            width: '14px', 
            height: '14px', 
            border: '2px solid rgba(255,255,255,0.3)', 
            borderTop: '2px solid white', 
            borderRadius: '50%',
            animation: 'spin 0.8s linear infinite'
          }}></div>
          Yükleniyor...
        </span>
      ) : (
        <>
          {icon && <span style={{ fontSize: '1.1rem' }}>{icon}</span>}
          {children}
        </>
      )}
    </button>
  );
};

export default ActionButton;
