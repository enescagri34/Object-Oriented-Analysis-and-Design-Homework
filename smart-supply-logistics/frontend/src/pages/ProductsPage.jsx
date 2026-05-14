import React, { useState, useEffect } from 'react';
import productApi from '../api/productApi';
import PageHeader from '../components/PageHeader';
import StatCard from '../components/StatCard';
import SectionCard from '../components/SectionCard';
import StatusBadge from '../components/StatusBadge';
import AlertMessage from '../components/AlertMessage';
import ActionButton from '../components/ActionButton';

const ProductsPage = () => {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    fetchProducts();
  }, []);

  const fetchProducts = async () => {
    try {
      setLoading(true);
      const response = await productApi.getProducts();
      setProducts(response.data);
      setError(null);
    } catch (err) {
      setError('Ürünler yüklenirken hata oluştu: ' + (err.response?.data?.message || err.message));
    } finally {
      setLoading(false);
    }
  };

  const totalProducts = products.length;
  const activeProducts = products.filter(p => p.active).length;
  const compositeProducts = products.filter(p => p.productType === 'COMPOSITE').length;

  return (
    <div>
      <PageHeader 
        title="Ürünler" 
        subtitle="Sistemde kayıtlı tüm ürünlerin listesi ve detayları." 
      />

      <div className="grid animate-fade-in" style={{ marginBottom: '2.5rem' }}>
        <StatCard title="Toplam Ürün" value={totalProducts} color="#3b82f6" />
        <StatCard title="Aktif Ürünler" value={activeProducts} color="#10b981" />
        <StatCard title="Bileşik Ürünler" value={compositeProducts} color="#8b5cf6" />
      </div>

      <AlertMessage message={error} type="error" />

      <SectionCard 
        title="Ürün Listesi" 
        className="animate-fade-in"
        footer={
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', width: '100%' }}>
            <span style={{ fontSize: '0.85rem', color: 'var(--text-muted)', fontWeight: 600 }}>
              Toplam <strong style={{ color: 'var(--primary-color)' }}>{products.length}</strong> ürün listeleniyor.
            </span>
            <ActionButton variant="secondary" onClick={fetchProducts} loading={loading}>
              Listeyi Yenile
            </ActionButton>
          </div>
        }
      >
        {loading ? (
          <div style={{ padding: '4rem 0', textAlign: 'center', color: 'var(--text-muted)' }}>
            <div className="spinner" style={{ 
              width: '40px', 
              height: '40px', 
              border: '4px solid #f3f4f6', 
              borderTop: '4px solid var(--accent-color)', 
              borderRadius: '50%',
              margin: '0 auto 1rem',
              animation: 'spin 1s linear infinite'
            }}></div>
            <p style={{ fontWeight: 600 }}>Ürünler yükleniyor...</p>
          </div>
        ) : (
          <div className="table-container">
            <table>
              <thead>
                <tr>
                  <th>ID</th>
                  <th>Ürün Bilgisi</th>
                  <th>SKU</th>
                  <th>Kategori</th>
                  <th>Birim Fiyat</th>
                  <th>Min. Stok</th>
                  <th>Ürün Türü</th>
                  <th>Durum</th>
                </tr>
              </thead>
              <tbody>
                {products.length === 0 ? (
                  <tr>
                    <td colSpan="8" style={{ textAlign: 'center', padding: '3rem', color: 'var(--text-muted)' }}>
                      Kayıtlı ürün bulunamadı.
                    </td>
                  </tr>
                ) : (
                  products.map(p => (
                    <tr key={p.id}>
                      <td style={{ fontWeight: 700, color: 'var(--text-muted)', fontSize: '0.75rem' }}>#{p.id}</td>
                      <td>
                        <div style={{ fontWeight: 700, color: 'var(--primary-color)' }}>{p.name}</div>
                        <div style={{ fontSize: '0.7rem', color: 'var(--text-muted)' }}>{p.description || 'Açıklama yok'}</div>
                      </td>
                      <td><code style={{ backgroundColor: '#f1f5f9', padding: '2px 6px', borderRadius: '4px', fontSize: '0.75rem', fontWeight: 600 }}>{p.sku}</code></td>
                      <td>
                        <span style={{ fontSize: '0.85rem', fontWeight: 500 }}>{p.category}</span>
                      </td>
                      <td style={{ fontWeight: 800, color: 'var(--primary-color)' }}>
                        {new Intl.NumberFormat('tr-TR', { style: 'currency', currency: 'TRY' }).format(p.price)}
                      </td>
                      <td style={{ textAlign: 'center' }}>
                        <span style={{ fontWeight: 700 }}>{p.minimumStockLevel}</span>
                      </td>
                      <td>
                        <span style={{ 
                          fontSize: '0.7rem', 
                          padding: '3px 8px', 
                          backgroundColor: p.productType === 'COMPOSITE' ? '#f5f3ff' : '#f8fafc',
                          color: p.productType === 'COMPOSITE' ? '#7c3aed' : '#64748b',
                          borderRadius: '6px',
                          fontWeight: 800,
                          border: `1px solid ${p.productType === 'COMPOSITE' ? '#ddd6fe' : '#e2e8f0'}`,
                          textTransform: 'uppercase'
                        }}>
                          {p.productType === 'COMPOSITE' ? 'BİLEŞİK' : 'BASİT'}
                        </span>
                      </td>
                      <td>
                        <StatusBadge status={p.active ? 'ACTIVE' : 'INACTIVE'} />
                      </td>
                    </tr>
                  ))
                )}
              </tbody>
            </table>
          </div>
        )}
      </SectionCard>
    </div>
  );
};

export default ProductsPage;
