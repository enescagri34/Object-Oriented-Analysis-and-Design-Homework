import React, { useState } from 'react';
import stockApi from '../api/stockApi';
import PageHeader from '../components/PageHeader';
import SectionCard from '../components/SectionCard';
import StatusBadge from '../components/StatusBadge';
import AlertMessage from '../components/AlertMessage';
import StatCard from '../components/StatCard';
import ActionButton from '../components/ActionButton';

const StocksPage = () => {
  const [productId, setProductId] = useState('');
  const [stockInfo, setStockInfo] = useState(null);
  const [loading, setLoading] = useState(false);
  
  const currentUser = JSON.parse(localStorage.getItem('currentUser') || '{}');
  const role = currentUser.role || 'GUEST';
  const [error, setError] = useState(null);

  const handleGetStock = async (e) => {
    e.preventDefault();
    if (!productId) return;

    try {
      setLoading(true);
      setError(null);
      const response = await stockApi.getStockByProductId(productId);
      setStockInfo(response.data);
    } catch (err) {
      setError('Stok bilgisi bulunamadı: ' + (err.response?.data?.message || err.message));
      setStockInfo(null);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div>
      <PageHeader 
        title="Stoklar" 
        subtitle="Ürün stok seviyelerini takip edin ve kritik seviye uyarılarını görüntüleyin." 
      />

      <div style={{ maxWidth: '600px', marginBottom: '2rem' }} className="animate-fade-in">
        <SectionCard title="Hızlı Stok Sorgulama">
          <form onSubmit={handleGetStock}>
            <div className="form-group">
              <label>Ürün ID</label>
              <div style={{ display: 'flex', gap: '0.75rem' }}>
                <input 
                  type="number" 
                  value={productId} 
                  onChange={(e) => setProductId(e.target.value)} 
                  placeholder="Örn: 1"
                  required
                />
                <ActionButton type="submit" loading={loading}>
                  Sorgula
                </ActionButton>
              </div>
            </div>
          </form>
        </SectionCard>
      </div>

      <AlertMessage message={error} type="error" />

      {stockInfo && (
        <div className="animate-fade-in">
          <div className="grid" style={{ marginBottom: '2rem' }}>
            <StatCard 
              title="Mevcut Miktar" 
              value={`${stockInfo.quantity} Adet`} 
              color={stockInfo.belowThreshold ? 'var(--danger-color)' : 'var(--success-color)'}
            />
            <StatCard 
              title="Min. Stok Seviyesi" 
              value={`${stockInfo.minimumStockLevel} Adet`} 
              color="var(--accent-color)"
            />
            <StatCard 
              title="Eşik Durumu" 
              value={stockInfo.belowThreshold ? 'KRİTİK' : 'GÜVENLİ'} 
              color={stockInfo.belowThreshold ? 'var(--danger-color)' : 'var(--success-color)'}
            />
          </div>

          <SectionCard 
            title="Stok Detayları" 
          >
            <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(250px, 1fr))', gap: '2.5rem', padding: '0.5rem' }}>
              <div>
                <div style={{ marginBottom: '1.5rem' }}>
                  <span style={{ color: 'var(--text-muted)', fontSize: '0.75rem', fontWeight: 700, textTransform: 'uppercase' }}>Ürün Bilgisi</span>
                  <div style={{ fontWeight: 800, fontSize: '1.35rem', color: 'var(--primary-color)', marginTop: '4px' }}>{stockInfo.productName}</div>
                </div>
                <div>
                  <span style={{ color: 'var(--text-muted)', fontSize: '0.75rem', fontWeight: 700, textTransform: 'uppercase' }}>SKU Kod</span>
                  <div style={{ marginTop: '4px' }}>
                    <code style={{ fontSize: '1rem', backgroundColor: '#f1f5f9', padding: '4px 10px', borderRadius: '6px', fontWeight: 600 }}>{stockInfo.sku}</code>
                  </div>
                </div>
              </div>
              
              <div style={{ 
                padding: '1.5rem', 
                borderRadius: '16px', 
                backgroundColor: stockInfo.belowThreshold ? '#fff1f2' : '#f0fdf4',
                border: `1px solid ${stockInfo.belowThreshold ? '#ffe4e6' : '#dcfce7'}`,
                display: 'flex',
                flexDirection: 'column',
                alignItems: 'center',
                justifyContent: 'center',
                textAlign: 'center'
              }}>
                <div style={{ 
                  width: '48px', 
                  height: '48px', 
                  borderRadius: '50%', 
                  backgroundColor: stockInfo.belowThreshold ? 'var(--danger-color)' : 'var(--success-color)',
                  color: 'white',
                  display: 'flex',
                  alignItems: 'center',
                  justifyContent: 'center',
                  fontSize: '1.5rem',
                  marginBottom: '1rem',
                  boxShadow: '0 4px 10px rgba(0,0,0,0.1)'
                }}>
                  {stockInfo.belowThreshold ? '!' : '✓'}
                </div>
                <h4 style={{ margin: '0 0 0.5rem 0', color: stockInfo.belowThreshold ? '#991b1b' : '#166534', fontWeight: 800 }}>
                  {stockInfo.belowThreshold ? 'Kritik Seviye Altında' : 'Stok Seviyesi Normal'}
                </h4>
                <p style={{ margin: 0, fontSize: '0.85rem', color: stockInfo.belowThreshold ? '#b91c1c' : '#15803d', fontWeight: 500 }}>
                  {stockInfo.belowThreshold 
                    ? 'Acil tedarik yapılması önerilir.' 
                    : 'Mevcut stok operasyonlar için yeterlidir.'}
                </p>
              </div>
            </div>
          </SectionCard>
        </div>
      )}
    </div>
  );
};

export default StocksPage;
