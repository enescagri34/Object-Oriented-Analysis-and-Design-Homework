import React from 'react';

const JsonViewer = ({ data, title = "API Yanıtı (JSON)" }) => {
  if (!data) return null;

  return (
    <div style={{ marginTop: '1.5rem', overflow: 'hidden', borderRadius: 'var(--radius-lg)', border: '1px solid #334155' }}>
      <div style={{ 
        display: 'flex', 
        justifyContent: 'space-between', 
        alignItems: 'center',
        padding: '0.75rem 1.25rem',
        backgroundColor: '#1e293b',
        color: '#94a3b8',
        borderBottom: '1px solid #334155',
        fontSize: '0.7rem',
        fontWeight: 700,
        textTransform: 'uppercase',
        letterSpacing: '0.1em'
      }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '8px' }}>
          <div style={{ width: '8px', height: '8px', borderRadius: '50%', backgroundColor: '#ef4444' }}></div>
          <div style={{ width: '8px', height: '8px', borderRadius: '50%', backgroundColor: '#f59e0b' }}></div>
          <div style={{ width: '8px', height: '8px', borderRadius: '50%', backgroundColor: '#10b981' }}></div>
          <span style={{ marginLeft: '8px' }}>{title}</span>
        </div>
        <span style={{ opacity: 0.7 }}>application/json</span>
      </div>
      <pre style={{ 
        margin: 0, 
        padding: '1.5rem',
        backgroundColor: '#0f172a',
        color: '#e2e8f0',
        fontSize: '0.85rem',
        lineHeight: '1.6',
        maxHeight: '400px',
        overflowY: 'auto',
        borderRadius: 0,
        border: 'none'
      }}>
        {JSON.stringify(data, null, 2)}
      </pre>
    </div>
  );
};

export default JsonViewer;
