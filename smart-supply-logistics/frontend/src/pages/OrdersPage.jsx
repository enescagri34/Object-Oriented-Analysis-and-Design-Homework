import React, { useState, useEffect, useMemo } from 'react';
import orderApi from '../api/orderApi';
import productApi from '../api/productApi';
import PageHeader from '../components/PageHeader';
import AlertMessage from '../components/AlertMessage';
import StatusBadge from '../components/StatusBadge';
import JsonViewer from '../components/JsonViewer';
import './OrdersPage.css';

const OrdersPage = () => {
  // Products
  const [products, setProducts] = useState([]);
  const [productsLoading, setProductsLoading] = useState(true);

  // Cart
  const [cart, setCart] = useState([]);

  // Customer
  const [customerId, setCustomerId] = useState('3');

  // Order creation
  const [orderLoading, setOrderLoading] = useState(false);
  const [orderResult, setOrderResult] = useState(null);
  const [showResultJson, setShowResultJson] = useState(false);

  // Order operations
  const [orderId, setOrderId] = useState('');
  const [opsLoading, setOpsLoading] = useState(false);
  const [opsResult, setOpsResult] = useState(null);
  const [showOpsJson, setShowOpsJson] = useState(false);

  // Alert
  const [alert, setAlert] = useState(null);

  // Active tab
  const [activeTab, setActiveTab] = useState('shop');
  
  const currentUser = JSON.parse(localStorage.getItem('currentUser') || '{}');
  const role = currentUser.role || 'GUEST';

  useEffect(() => {
    loadProducts();
  }, []);

  const loadProducts = async () => {
    try {
      setProductsLoading(true);
      const res = await productApi.getProducts();
      const data = Array.isArray(res.data) ? res.data : (res.data?.content || []);
      setProducts(data);
    } catch (err) {
      setAlert({ type: 'error', message: 'Ürünler yüklenirken hata oluştu.' });
    } finally {
      setProductsLoading(false);
    }
  };

  // ── Cart helpers ──
  const addToCart = (product) => {
    setCart(prev => {
      const exists = prev.find(item => item.id === product.id);
      if (exists) {
        return prev.map(item =>
          item.id === product.id ? { ...item, quantity: item.quantity + 1 } : item
        );
      }
      return [...prev, {
        id: product.id,
        name: product.name,
        sku: product.sku,
        price: product.price || 0,
        productType: product.productType,
        quantity: 1
      }];
    });
    setAlert({ type: 'success', message: `${product.name} sepete eklendi.` });
    setTimeout(() => setAlert(null), 2000);
  };

  const increaseQuantity = (productId) => {
    setCart(prev => prev.map(item =>
      item.id === productId ? { ...item, quantity: item.quantity + 1 } : item
    ));
  };

  const decreaseQuantity = (productId) => {
    setCart(prev => prev.map(item =>
      item.id === productId && item.quantity > 1
        ? { ...item, quantity: item.quantity - 1 }
        : item
    ));
  };

  const removeFromCart = (productId) => {
    const item = cart.find(i => i.id === productId);
    setCart(prev => prev.filter(i => i.id !== productId));
    if (item) {
      setAlert({ type: 'info', message: `${item.name} sepetten kaldırıldı.` });
      setTimeout(() => setAlert(null), 2000);
    }
  };

  const cartTotal = useMemo(() =>
    cart.reduce((sum, item) => sum + item.price * item.quantity, 0), [cart]
  );
  const cartItemCount = useMemo(() =>
    cart.reduce((sum, item) => sum + item.quantity, 0), [cart]
  );

  const createOrderPayload = () => ({
    customerId: Number(customerId),
    items: cart.map(item => ({ productId: item.id, quantity: item.quantity }))
  });

  const formatCurrency = (val) =>
    new Intl.NumberFormat('tr-TR', { style: 'currency', currency: 'TRY' }).format(val || 0);

  // ── Order actions ──
  const handleCreateOrder = async () => {
    if (cart.length === 0) return;
    try {
      setOrderLoading(true);
      setAlert(null);
      setOrderResult(null);
      const payload = createOrderPayload();
      const res = await orderApi.createOrder(payload);
      setOrderResult(res.data);
      if (res.data.id) setOrderId(String(res.data.id));
      setAlert({ type: 'success', message: `Sipariş #${res.data.orderNumber || res.data.id} başarıyla oluşturuldu!` });
      setCart([]);
    } catch (err) {
      const msg = err.response?.data?.message || err.message;
      setAlert({ type: 'error', message: `Sipariş oluşturulamadı: ${msg}` });
      setOrderResult({ error: err.response?.data || err.message });
    } finally {
      setOrderLoading(false);
    }
  };

  const handleGetOrder = async () => {
    if (!orderId) return;
    try {
      setOpsLoading(true);
      setAlert(null);
      const res = await orderApi.getOrderById(orderId);
      setOpsResult(res.data);
    } catch (err) {
      const msg = err.response?.data?.message || err.message;
      setAlert({ type: 'error', message: `Sipariş getirilemedi: ${msg}` });
      setOpsResult({ error: err.response?.data || err.message });
    } finally {
      setOpsLoading(false);
    }
  };

  const handleAction = async (action) => {
    if (!orderId) return;
    try {
      setOpsLoading(true);
      setAlert(null);
      let res, actionName;
      if (action === 'prepare') {
        res = await orderApi.startPreparing(orderId);
        actionName = 'Hazırlama süreci başlatıldı.';
      }
      if (action === 'cancel') {
        res = await orderApi.cancelOrder(orderId);
        actionName = 'Sipariş iptal edildi.';
      }
      setOpsResult(res.data);
      setAlert({ type: 'success', message: actionName });
    } catch (err) {
      const msg = err.response?.data?.message || err.message;
      setAlert({ type: 'error', message: `İşlem başarısız: ${msg}` });
      setOpsResult({ error: err.response?.data || err.message });
    } finally {
      setOpsLoading(false);
    }
  };

  // ── Render helpers ──
  const renderProductCard = (product) => {
    const inCart = cart.find(i => i.id === product.id);
    return (
      <div className="op-product-card" key={product.id}>
        <div className="op-product-card__header">
          <span className="op-product-type-badge">{product.productType || 'STANDARD'}</span>
        </div>
        <h4 className="op-product-card__name">{product.name}</h4>
        <p className="op-product-card__sku">{product.sku}</p>
        <div className="op-product-card__price">{formatCurrency(product.price)}</div>
        {product.minimumStock != null && (
          <p className="op-product-card__min-stock">Min. stok: {product.minimumStock} adet</p>
        )}
        <button
          className={`op-add-to-cart-btn ${inCart ? 'op-add-to-cart-btn--in-cart' : ''}`}
          onClick={() => addToCart(product)}
        >
          {inCart ? `Sepette (${inCart.quantity})` : 'Sepete Ekle'}
        </button>
      </div>
    );
  };

  const renderCart = () => (
    <div className="op-cart-section">
      <div className="op-section-title">
        <h3>Sepetim {cart.length > 0 && <span className="op-cart-count">{cartItemCount}</span>}</h3>
      </div>

      {cart.length === 0 ? (
        <div className="op-empty-cart">
          <p className="op-empty-cart__title">Sepetiniz boş</p>
          <p className="op-empty-cart__subtitle">Sipariş oluşturmak için ürün ekleyin.</p>
        </div>
      ) : (
        <div className="op-cart-items">
          {cart.map(item => (
            <div className="op-cart-item" key={item.id}>
              <div className="op-cart-item__info">
                <span className="op-cart-item__name">{item.name}</span>
                <span className="op-cart-item__unit-price">{formatCurrency(item.price)} / adet</span>
              </div>
              <div className="op-cart-item__controls">
                <button className="op-qty-btn" onClick={() => decreaseQuantity(item.id)} disabled={item.quantity <= 1}>−</button>
                <span className="op-qty-value">{item.quantity}</span>
                <button className="op-qty-btn" onClick={() => increaseQuantity(item.id)}>+</button>
              </div>
              <div className="op-cart-item__total">{formatCurrency(item.price * item.quantity)}</div>
              <button className="op-remove-btn" onClick={() => removeFromCart(item.id)} title="Kaldır">✕</button>
            </div>
          ))}
        </div>
      )}

      {/* Order Summary */}
      {cart.length > 0 && (
        <div className="op-order-summary">
          <div className="op-section-title" style={{ marginBottom: '1rem' }}>
            <h3>Sipariş Özeti</h3>
          </div>
          <div className="op-summary-rows">
            <div className="op-summary-row">
              <span>Ürün çeşidi</span>
              <span>{cart.length}</span>
            </div>
            <div className="op-summary-row">
              <span>Toplam adet</span>
              <span>{cartItemCount}</span>
            </div>
            <div className="op-summary-row op-summary-row--total">
              <span>Ara toplam</span>
              <span>{formatCurrency(cartTotal)}</span>
            </div>
          </div>
          <div className="op-customer-input">
            <label htmlFor="customerId">Müşteri ID</label>
            <input
              id="customerId"
              type="number"
              value={customerId}
              onChange={e => setCustomerId(e.target.value)}
              min="1"
            />
          </div>
          <button
            className="op-create-order-btn"
            onClick={handleCreateOrder}
            disabled={cart.length === 0 || orderLoading}
          >
            {orderLoading ? (
              <span className="op-btn-loading"><span className="op-spinner"></span> Oluşturuluyor...</span>
            ) : (
              'Siparişi Oluştur'
            )}
          </button>
        </div>
      )}
    </div>
  );

  const renderOrderResult = () => {
    if (!orderResult) return null;
    if (orderResult.error) {
      return (
        <div className="op-result-card op-result-card--error animate-fade-in">
          <div className="op-result-header">Sipariş oluşturulamadı</div>
          <JsonViewer data={orderResult} title="Hata Detayı" />
        </div>
      );
    }
    return (
      <div className="op-result-card animate-fade-in">
        <div className="op-result-header">Sipariş başarıyla oluşturuldu</div>
        <div className="op-result-grid">
          <div className="op-result-field">
            <span className="op-result-label">Sipariş No</span>
            <span className="op-result-value op-result-value--primary">#{orderResult.orderNumber || orderResult.id}</span>
          </div>
          <div className="op-result-field">
            <span className="op-result-label">Müşteri</span>
            <span className="op-result-value">{orderResult.customerId || '-'}</span>
          </div>
          <div className="op-result-field">
            <span className="op-result-label">Durum</span>
            <StatusBadge status={orderResult.status} />
          </div>
          <div className="op-result-field">
            <span className="op-result-label">Toplam Tutar</span>
            <span className="op-result-value op-result-value--accent">{formatCurrency(orderResult.totalAmount)}</span>
          </div>
          {orderResult.createdAt && (
            <div className="op-result-field">
              <span className="op-result-label">Oluşturulma Tarihi</span>
              <span className="op-result-value">{new Date(orderResult.createdAt).toLocaleString('tr-TR')}</span>
            </div>
          )}
        </div>
        <button className="op-json-toggle" onClick={() => setShowResultJson(!showResultJson)}>
          {showResultJson ? 'Teknik Detayları Gizle' : 'Teknik Detaylar'}
        </button>
        {showResultJson && <JsonViewer data={orderResult} title="Yanıt Detayı" />}
      </div>
    );
  };

  const renderOpsSection = () => (
    <div className="op-ops-section">
      <div className="op-section-title">
        <h3>Sipariş Durumu ve İşlemler</h3>
      </div>

      <div className="op-ops-form">
        <div className="op-ops-input-row">
          <label htmlFor="opsOrderId">Sipariş ID</label>
          <input
            id="opsOrderId"
            type="number"
            value={orderId}
            onChange={e => setOrderId(e.target.value)}
            placeholder="Örn: 1"
          />
        </div>
        <div className="op-ops-buttons">
          <button className="op-ops-btn op-ops-btn--info" onClick={handleGetOrder} disabled={!orderId || opsLoading}>
            Siparişi Getir
          </button>
          <button 
            className="op-ops-btn op-ops-btn--purple" 
            onClick={() => handleAction('prepare')} 
            disabled={!orderId || opsLoading || !['ADMIN', 'WAREHOUSE_STAFF'].includes(role)}
            title={!['ADMIN', 'WAREHOUSE_STAFF'].includes(role) ? "Bu işlem için yetkiniz yok" : ""}
          >
            Hazırlamaya Al
          </button>
          <button 
            className="op-ops-btn op-ops-btn--danger" 
            onClick={() => handleAction('cancel')} 
            disabled={!orderId || opsLoading || !['ADMIN', 'CUSTOMER'].includes(role)}
            title={!['ADMIN', 'CUSTOMER'].includes(role) ? "Bu işlem için yetkiniz yok" : ""}
          >
            İptal Et
          </button>
        </div>
      </div>

      {opsResult && (
        <div className="op-result-card animate-fade-in" style={{ marginTop: '1.5rem' }}>
          {opsResult.error ? (
            <>
              <div className="op-result-header">İşlem başarısız</div>
              <JsonViewer data={opsResult} title="Hata Detayı" />
            </>
          ) : (
            <>
              <div className="op-result-grid">
                <div className="op-result-field">
                  <span className="op-result-label">Sipariş No</span>
                  <span className="op-result-value op-result-value--primary">#{opsResult.orderNumber || opsResult.id}</span>
                </div>
                <div className="op-result-field">
                  <span className="op-result-label">Müşteri</span>
                  <span className="op-result-value">{opsResult.customerId || '-'}</span>
                </div>
                <div className="op-result-field">
                  <span className="op-result-label">Durum</span>
                  <StatusBadge status={opsResult.status} />
                </div>
                <div className="op-result-field">
                  <span className="op-result-label">Toplam Tutar</span>
                  <span className="op-result-value op-result-value--accent">{formatCurrency(opsResult.totalAmount)}</span>
                </div>
              </div>
              <button className="op-json-toggle" onClick={() => setShowOpsJson(!showOpsJson)}>
                {showOpsJson ? 'Teknik Detayları Gizle' : 'Teknik Detaylar'}
              </button>
              {showOpsJson && <JsonViewer data={opsResult} title="Yanıt Detayı" />}
            </>
          )}
        </div>
      )}
    </div>
  );

  return (
    <div className="op-page">
      <PageHeader
        title="Siparişler"
        subtitle="Ürün seçin, sepetinizi oluşturun ve sipariş verin."
      />

      <AlertMessage message={alert?.message} type={alert?.type} />

      {/* Tab Navigation */}
      <div className="op-tabs">
        <button
          className={`op-tab ${activeTab === 'shop' ? 'op-tab--active' : ''}`}
          onClick={() => setActiveTab('shop')}
        >
          Sipariş Oluştur
          {cart.length > 0 && <span className="op-tab-badge">{cartItemCount}</span>}
        </button>
        <button
          className={`op-tab ${activeTab === 'manage' ? 'op-tab--active' : ''}`}
          onClick={() => setActiveTab('manage')}
        >
          Sipariş İşlemleri
        </button>
      </div>

      {activeTab === 'shop' && (
        <div className="op-shop-layout animate-fade-in">
          {/* Products */}
          <div className="op-products-area">
            <div className="op-section-title">
              <h3>Ürünler</h3>
              <span className="op-product-count">{products.length} ürün</span>
            </div>
            {productsLoading ? (
              <div className="op-loading">
                <span className="op-spinner op-spinner--lg"></span>
                <p>Ürünler yükleniyor...</p>
              </div>
            ) : products.length === 0 ? (
              <div className="op-empty-cart">
                <p className="op-empty-cart__title">Ürün bulunamadı</p>
              </div>
            ) : (
              <div className="op-product-grid">
                {products.map(renderProductCard)}
              </div>
            )}
          </div>

          {/* Cart Sidebar */}
          <div className="op-cart-area">
            {renderCart()}
          </div>
        </div>
      )}

      {activeTab === 'shop' && renderOrderResult()}

      {activeTab === 'manage' && (
        <div className="animate-fade-in">
          {renderOpsSection()}
        </div>
      )}
    </div>
  );
};

export default OrdersPage;
