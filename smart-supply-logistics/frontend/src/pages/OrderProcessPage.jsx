import React, { useState, useEffect, useMemo } from 'react';
import orderProcessApi from '../api/orderProcessApi';
import productApi from '../api/productApi';
import PageHeader from '../components/PageHeader';
import AlertMessage from '../components/AlertMessage';
import StatusBadge from '../components/StatusBadge';
import JsonViewer from '../components/JsonViewer';
import './OrderProcessPage.css';

const PAYMENT_METHODS = [
  { value: 'CREDIT_CARD', label: 'Kredi Kartı' },
  { value: 'BANK_TRANSFER', label: 'Havale / EFT' },
  { value: 'CASH', label: 'Nakit' },
];

const OrderProcessPage = () => {
  const [products, setProducts] = useState([]);
  const [productsLoading, setProductsLoading] = useState(true);

  // Cart
  const [cart, setCart] = useState([]);
  const [customerId, setCustomerId] = useState('3');
  const [paymentMethod, setPaymentMethod] = useState('CREDIT_CARD');

  const currentUser = JSON.parse(localStorage.getItem('currentUser') || '{}');
  const role = currentUser.role || 'GUEST';

  // Result
  const [response, setResponse] = useState(null);
  const [loading, setLoading] = useState(false);
  const [alert, setAlert] = useState(null);
  const [showJson, setShowJson] = useState(false);

  useEffect(() => {
    loadProducts();
  }, []);

  const loadProducts = async () => {
    try {
      setProductsLoading(true);
      const res = await productApi.getProducts();
      const data = Array.isArray(res.data) ? res.data : (res.data?.content || []);
      setProducts(data);
    } catch {
      setAlert({ type: 'error', message: 'Ürünler yüklenirken hata oluştu.' });
    } finally {
      setProductsLoading(false);
    }
  };

  // Cart helpers
  const addToCart = (product) => {
    setCart(prev => {
      const exists = prev.find(i => i.id === product.id);
      if (exists) return prev.map(i => i.id === product.id ? { ...i, quantity: i.quantity + 1 } : i);
      return [...prev, { id: product.id, name: product.name, sku: product.sku, price: product.price || 0, quantity: 1 }];
    });
  };

  const increaseQuantity = (id) => setCart(prev => prev.map(i => i.id === id ? { ...i, quantity: i.quantity + 1 } : i));
  const decreaseQuantity = (id) => setCart(prev => prev.map(i => i.id === id && i.quantity > 1 ? { ...i, quantity: i.quantity - 1 } : i));
  const removeFromCart = (id) => setCart(prev => prev.filter(i => i.id !== id));

  const cartTotal = useMemo(() => cart.reduce((s, i) => s + i.price * i.quantity, 0), [cart]);
  const cartItemCount = useMemo(() => cart.reduce((s, i) => s + i.quantity, 0), [cart]);

  const formatCurrency = (v) => new Intl.NumberFormat('tr-TR', { style: 'currency', currency: 'TRY' }).format(v || 0);

  const handleProcess = async () => {
    if (cart.length === 0) return;
    try {
      setLoading(true);
      setAlert(null);
      setResponse(null);
      const payload = {
        customerId: Number(customerId),
        paymentMethodType: paymentMethod,
        items: cart.map(i => ({ productId: i.id, quantity: i.quantity }))
      };
      const res = await orderProcessApi.createAndPay(payload);
      setResponse(res.data);
      setAlert({ type: 'success', message: 'Sipariş ve ödeme başarıyla tamamlandı!' });
      setCart([]);
    } catch (err) {
      const msg = err.response?.data?.message || err.message;
      setAlert({ type: 'error', message: `İşlem hatası: ${msg}` });
      setResponse({ error: err.response?.data || err.message });
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="opp-page">
      <PageHeader
        title="Hızlı Sipariş"
        subtitle="Bu ekranda sipariş oluşturma ve ödeme işlemi tek adımda tamamlanır."
      />

      <AlertMessage message={alert?.message} type={alert?.type} />

      {/* Steps indicator */}
      <div className="opp-steps">
        <div className={`opp-step ${cart.length === 0 ? 'opp-step--active' : 'opp-step--done'}`}>
          <span className="opp-step__number">{cart.length > 0 ? '' : '1'}</span>
          <span className="opp-step__label">Ürün Seçimi</span>
        </div>
        <div className="opp-step__line"></div>
        <div className={`opp-step ${cart.length > 0 && !response ? 'opp-step--active' : response ? 'opp-step--done' : ''}`}>
          <span className="opp-step__number">{response ? '' : '2'}</span>
          <span className="opp-step__label">Ödeme</span>
        </div>
        <div className="opp-step__line"></div>
        <div className={`opp-step ${response && !response.error ? 'opp-step--active' : ''}`}>
          <span className="opp-step__number">3</span>
          <span className="opp-step__label">Tamamlandı</span>
        </div>
      </div>

      <div className="opp-layout animate-fade-in">
        {/* Products */}
        <div className="opp-products-area">
          <div className="opp-section-title">
            <h3>Ürünler</h3>
            <span className="opp-count-badge">{products.length} ürün</span>
          </div>

          {productsLoading ? (
            <div className="opp-loading"><span className="opp-spinner opp-spinner--lg"></span><p>Ürünler yükleniyor...</p></div>
          ) : (
            <div className="opp-product-grid">
              {products.map(product => {
                const inCart = cart.find(i => i.id === product.id);
                return (
                  <div className="opp-product-card" key={product.id}>
                    <div className="opp-product-card__badge">{product.productType || 'STANDARD'}</div>
                    <h4 className="opp-product-card__name">{product.name}</h4>
                    <p className="opp-product-card__sku">{product.sku}</p>
                    <div className="opp-product-card__price">{formatCurrency(product.price)}</div>
                    <button
                      className={`opp-add-btn ${inCart ? 'opp-add-btn--active' : ''}`}
                      onClick={() => addToCart(product)}
                    >
                      {inCart ? `Sepette (${inCart.quantity})` : 'Sepete Ekle'}
                    </button>
                  </div>
                );
              })}
            </div>
          )}
        </div>

        {/* Sidebar: Cart + Payment + Summary */}
        <div className="opp-sidebar">
          {/* Cart */}
          <div className="opp-card">
            <div className="opp-section-title">
              <h3>Sepetim {cartItemCount > 0 && <span className="opp-cart-badge">{cartItemCount}</span>}</h3>
            </div>

            {cart.length === 0 ? (
              <div className="opp-empty">
                <p className="opp-empty__title">Sepetiniz boş</p>
                <p className="opp-empty__sub">Ürün seçerek başlayın.</p>
              </div>
            ) : (
              <div className="opp-cart-items">
                {cart.map(item => (
                  <div className="opp-cart-item" key={item.id}>
                    <div className="opp-cart-item__info">
                      <span className="opp-cart-item__name">{item.name}</span>
                      <span className="opp-cart-item__price">{formatCurrency(item.price)} / adet</span>
                    </div>
                    <div className="opp-cart-item__controls">
                      <button className="opp-qty-btn" onClick={() => decreaseQuantity(item.id)} disabled={item.quantity <= 1}>−</button>
                      <span className="opp-qty-val">{item.quantity}</span>
                      <button className="opp-qty-btn" onClick={() => increaseQuantity(item.id)}>+</button>
                    </div>
                    <span className="opp-cart-item__total">{formatCurrency(item.price * item.quantity)}</span>
                    <button className="opp-remove-btn" onClick={() => removeFromCart(item.id)}>✕</button>
                  </div>
                ))}
              </div>
            )}
          </div>

          {/* Payment Method */}
          {cart.length > 0 && (
            <div className="opp-card animate-fade-in">
              <div className="opp-section-title">
                <h3>Ödeme Yöntemi</h3>
              </div>
              <div className="opp-payment-options">
                {PAYMENT_METHODS.map(pm => (
                  <label
                    key={pm.value}
                    className={`opp-payment-option ${paymentMethod === pm.value ? 'opp-payment-option--selected' : ''}`}
                  >
                    <input
                      type="radio"
                      name="paymentMethod"
                      value={pm.value}
                      checked={paymentMethod === pm.value}
                      onChange={e => setPaymentMethod(e.target.value)}
                    />
                    <span className="opp-payment-option__label">{pm.label}</span>
                  </label>
                ))}
              </div>
            </div>
          )}

          {/* Summary */}
          {cart.length > 0 && (
            <div className="opp-card opp-summary-card animate-fade-in">
              <div className="opp-section-title">
                <h3>Sipariş Özeti</h3>
              </div>
              <div className="opp-summary-rows">
                <div className="opp-summary-row"><span>Ürün çeşidi</span><span>{cart.length}</span></div>
                <div className="opp-summary-row"><span>Toplam adet</span><span>{cartItemCount}</span></div>
                <div className="opp-summary-row"><span>Ödeme</span><span>{PAYMENT_METHODS.find(p => p.value === paymentMethod)?.label}</span></div>
                <div className="opp-summary-row opp-summary-row--total"><span>Toplam</span><span>{formatCurrency(cartTotal)}</span></div>
              </div>
              <div className="opp-customer-input">
                <label htmlFor="oppCustomerId">Müşteri ID</label>
                <input id="oppCustomerId" type="number" value={customerId} onChange={e => setCustomerId(e.target.value)} min="1" />
              </div>
              <button 
                className="opp-submit-btn" 
                onClick={handleProcess} 
                disabled={cart.length === 0 || loading || !['ADMIN', 'CUSTOMER'].includes(role)}
                title={!['ADMIN', 'CUSTOMER'].includes(role) ? "Bu işlem için yetkiniz yok" : ""}
              >
                {loading ? <span className="opp-btn-loading"><span className="opp-spinner"></span> İşleniyor...</span> : 'Sipariş ve Ödeme Yap'}
              </button>
            </div>
          )}
        </div>
      </div>

      {/* Result */}
      {response && (
        <div className="opp-result animate-fade-in">
          {response.error ? (
            <div className="opp-result-card opp-result-card--error">
              <div className="opp-result-header">İşlem tamamlanamadı</div>
              <JsonViewer data={response} title="Hata Detayı" />
            </div>
          ) : (
            <div className="opp-result-card">
              <div className="opp-result-header">Sipariş ve ödeme başarıyla tamamlandı</div>
              <div className="opp-result-grid">
                <div className="opp-result-field">
                  <span className="opp-result-label">Sipariş Durumu</span>
                  <StatusBadge status={response.orderStatus || 'SUCCESS'} />
                </div>
                <div className="opp-result-field">
                  <span className="opp-result-label">Ödeme Durumu</span>
                  <StatusBadge status={response.paymentStatus || 'COMPLETED'} />
                </div>
                {response.message && (
                  <div className="opp-result-field" style={{ gridColumn: '1 / -1' }}>
                    <span className="opp-result-label">Mesaj</span>
                    <span className="opp-result-value">{response.message}</span>
                  </div>
                )}
              </div>
              <button className="opp-json-toggle" onClick={() => setShowJson(!showJson)}>
                {showJson ? 'Teknik Detayları Gizle' : 'Teknik Detaylar'}
              </button>
              {showJson && <JsonViewer data={response} title="Yanıt Detayı" />}
            </div>
          )}
        </div>
      )}
    </div>
  );
};

export default OrderProcessPage;
