import React from 'react';

const AlertMessage = ({ message, type = 'success' }) => {
  if (!message) return null;

  const styles = {
    success: { bg: '#f0fdf4', text: '#166534', border: '#bbf7d0', icon: 'check_circle' },
    error: { bg: '#fef2f2', text: '#991b1b', border: '#fecaca', icon: 'error' },
    info: { bg: '#eff6ff', text: '#1e40af', border: '#bfdbfe', icon: 'info' },
    warning: { bg: '#fffbeb', text: '#92400e', border: '#fde68a', icon: 'warning' }
  };

  const icons = {
    success: '✓',
    error: '✕',
    info: 'i',
    warning: '!'
  };

  const style = styles[type] || styles.info;
  const icon = icons[type] || icons.info;

  return (
    <div className="animate-fade-in" style={{
      padding: '1.25rem 1.5rem',
      borderRadius: 'var(--radius-lg)',
      backgroundColor: style.bg,
      color: style.text,
      border: `1px solid ${style.border}`,
      marginBottom: '1.5rem',
      display: 'flex',
      alignItems: 'center',
      gap: '1rem',
      fontSize: '0.95rem',
      fontWeight: 600,
      boxShadow: '0 2px 4px rgba(0,0,0,0.02)'
    }}>
      <span style={{ 
        display: 'flex', 
        alignItems: 'center', 
        justifyContent: 'center', 
        width: '24px', 
        height: '24px', 
        borderRadius: '50%', 
        backgroundColor: style.text, 
        color: 'white', 
        fontSize: '14px', 
        fontWeight: 'bold',
        flexShrink: 0
      }}>
        {icon}
      </span>
      <div style={{ flexGrow: 1 }}>{message}</div>
    </div>
  );
};

export default AlertMessage;
