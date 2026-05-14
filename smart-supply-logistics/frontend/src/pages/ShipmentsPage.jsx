import React, { useState } from 'react';
import shipmentApi from '../api/shipmentApi';
import PageHeader from '../components/PageHeader';
import AlertMessage from '../components/AlertMessage';
import StatusBadge from '../components/StatusBadge';
import JsonViewer from '../components/JsonViewer';
import './ShipmentsPage.css';

const CARGO_COMPANIES = [
  { value: 'ARAS', label: 'Aras Kargo' },
  { value: 'YURTICI', label: 'Yurtiçi Kargo' },
  { value: 'GLOBAL_EXPRESS', label: 'Global Express' },
];

const EXTRA_SERVICES = [
  { value: 'INSURANCE', label: 'Sigortalı Gönderim', desc: 'Kargo sigortası' },
  { value: 'FRAGILE_PROTECTION', label: 'Kırılacak Eşya Koruması', desc: 'Hassas paket koruması' },
];

const ShipmentsPage = () => {
  // Create form
  const [orderId, setOrderId] = useState('1');
  const [cargoCompany, setCargoCompany] = useState('ARAS');
  const [weightKg, setWeightKg] = useState('2.5');
  const [distanceKm, setDistanceKm] = useState('120');
  const [extraServices, setExtraServices] = useState(['INSURANCE']);

  const currentUser = JSON.parse(localStorage.getItem('currentUser') || '{}');
  const role = currentUser.role || 'GUEST';

  // Management
  const [shipmentId, setShipmentId] = useState('');

  // State
  const [createResponse, setCreateResponse] = useState(null);
  const [manageResponse, setManageResponse] = useState(null);
  const [loading, setLoading] = useState(false);
  const [alert, setAlert] = useState(null);
  const [showCreateJson, setShowCreateJson] = useState(false);
  const [showManageJson, setShowManageJson] = useState(false);

  // Active tab
  const [activeTab, setActiveTab] = useState('create');

  const toggleService = (svc) => {
    setExtraServices(prev =>
      prev.includes(svc) ? prev.filter(s => s !== svc) : [...prev, svc]
    );
  };

  const handleCreateShipment = async () => {
    try {
      setLoading(true);
      setAlert(null);
      setCreateResponse(null);
      const payload = {
        orderId: Number(orderId),
        cargoCompanyType: cargoCompany,
        weightKg: parseFloat(weightKg),
        distanceKm: parseFloat(distanceKm),
        extraServices
      };
      const res = await shipmentApi.createShipment(payload);
      setCreateResponse(res.data);
      if (res.data.id) {
        setShipmentId(String(res.data.id));
        setAlert({ type: 'success', message: 'Kargo kaydı başarıyla oluşturuldu!' });
      }
    } catch (err) {
      const msg = err.response?.data?.message || err.message;
      setAlert({ type: 'error', message: `Kargo oluşturulamadı: ${msg}` });
      setCreateResponse({ error: err.response?.data || err.message });
    } finally {
      setLoading(false);
    }
  };

  const handleMarkDelivered = async () => {
    if (!shipmentId) return;
    try {
      setLoading(true);
      setAlert(null);
      const res = await shipmentApi.markDelivered(shipmentId);
      setManageResponse(res.data);
      setAlert({ type: 'success', message: 'Kargo teslim edildi olarak işaretlendi.' });
    } catch (err) {
      const msg = err.response?.data?.message || err.message;
      setAlert({ type: 'error', message: `İşlem hatası: ${msg}` });
      setManageResponse({ error: err.response?.data || err.message });
    } finally {
      setLoading(false);
    }
  };

  const handleMarkReturned = async () => {
    if (!shipmentId) return;
    try {
      setLoading(true);
      setAlert(null);
      const res = await shipmentApi.markReturned(shipmentId);
      setManageResponse(res.data);
      setAlert({ type: 'success', message: 'Kargo iade olarak işaretlendi.' });
    } catch (err) {
      const msg = err.response?.data?.message || err.message;
      setAlert({ type: 'error', message: `İşlem hatası: ${msg}` });
      setManageResponse({ error: err.response?.data || err.message });
    } finally {
      setLoading(false);
    }
  };

  const formatCurrency = (v) => new Intl.NumberFormat('tr-TR', { style: 'currency', currency: 'TRY' }).format(v || 0);

  const renderShipmentResult = (data, showJson, setShowJson) => {
    if (!data) return null;
    if (data.error) {
      return (
        <div className="sp-result-card sp-result-card--error animate-fade-in">
          <div className="sp-result-header">İşlem başarısız</div>
          <JsonViewer data={data} title="Hata Detayı" />
        </div>
      );
    }
    return (
      <div className="sp-result-card animate-fade-in">
        {data.trackingNumber && <div className="sp-result-header">Kargo kaydı başarıyla oluşturuldu</div>}
        <div className="sp-shipment-details">
          {data.trackingNumber && (
            <div className="sp-detail-row sp-detail-row--highlight">
              <span className="sp-detail-label">Takip No</span>
              <code className="sp-tracking-code">{data.trackingNumber}</code>
            </div>
          )}
          {data.cargoCompany && (
            <div className="sp-detail-row">
              <span className="sp-detail-label">Kargo Firması</span>
              <span className="sp-detail-value">{data.cargoCompany}</span>
            </div>
          )}
          {data.basePrice != null && (
            <div className="sp-detail-row">
              <span className="sp-detail-label">Baz Ücret</span>
              <span className="sp-detail-value">{formatCurrency(data.basePrice)}</span>
            </div>
          )}
          {data.finalPrice != null && (
            <div className="sp-detail-row sp-detail-row--total">
              <span className="sp-detail-label">Toplam Tutar</span>
              <span className="sp-detail-value sp-detail-value--accent">{formatCurrency(data.finalPrice)}</span>
            </div>
          )}
          {data.status && (
            <div className="sp-detail-row">
              <span className="sp-detail-label">Durum</span>
              <StatusBadge status={data.status} />
            </div>
          )}
        </div>
        <button className="sp-json-toggle" onClick={() => setShowJson(!showJson)}>
          {showJson ? 'Teknik Detayları Gizle' : 'Teknik Detaylar'}
        </button>
        {showJson && <JsonViewer data={data} title="Yanıt Detayı" />}
      </div>
    );
  };

  return (
    <div className="sp-page">
      <PageHeader
        title="Kargo İşlemleri"
        subtitle="Kargo kaydı oluşturun, takip edin ve teslimat durumunu güncelleyin."
      />

      <AlertMessage message={alert?.message} type={alert?.type} />

      {/* Tabs */}
      <div className="sp-tabs">
        <button className={`sp-tab ${activeTab === 'create' ? 'sp-tab--active' : ''}`} onClick={() => setActiveTab('create')}>
          Kargo Oluştur
        </button>
        <button className={`sp-tab ${activeTab === 'manage' ? 'sp-tab--active' : ''}`} onClick={() => setActiveTab('manage')}>
          Teslimat İşlemleri
        </button>
      </div>

      {/* Create Tab */}
      {activeTab === 'create' && (
        <div className="sp-create-layout animate-fade-in">
          <div className="sp-form-area">
            {/* Order ID */}
            <div className="sp-card">
              <div className="sp-section-title">
                <h3>Sipariş Bilgisi</h3>
              </div>
              <div className="sp-field">
                <label htmlFor="spOrderId">Sipariş ID</label>
                <input id="spOrderId" type="number" value={orderId} onChange={e => setOrderId(e.target.value)} min="1" placeholder="Örn: 1" />
              </div>
            </div>

            {/* Cargo Company */}
            <div className="sp-card">
              <div className="sp-section-title">
                <h3>Kargo Firması</h3>
              </div>
              <div className="sp-cargo-options">
                {CARGO_COMPANIES.map(cc => (
                  <label key={cc.value} className={`sp-cargo-option ${cargoCompany === cc.value ? 'sp-cargo-option--selected' : ''}`}>
                    <input type="radio" name="cargoCompany" value={cc.value} checked={cargoCompany === cc.value} onChange={e => setCargoCompany(e.target.value)} />
                    <span className="sp-cargo-option__label">{cc.label}</span>
                  </label>
                ))}
              </div>
            </div>

            {/* Weight & Distance */}
            <div className="sp-card">
              <div className="sp-section-title">
                <h3>Kargo Detayları</h3>
              </div>
              <div className="sp-field-row">
                <div className="sp-field">
                  <label htmlFor="spWeight">Ağırlık (kg)</label>
                  <input id="spWeight" type="number" value={weightKg} onChange={e => setWeightKg(e.target.value)} min="0.1" step="0.1" />
                </div>
                <div className="sp-field">
                  <label htmlFor="spDistance">Mesafe (km)</label>
                  <input id="spDistance" type="number" value={distanceKm} onChange={e => setDistanceKm(e.target.value)} min="1" />
                </div>
              </div>
            </div>

            {/* Extra Services */}
            <div className="sp-card">
              <div className="sp-section-title">
                <h3>Ek Hizmetler</h3>
              </div>
              <div className="sp-service-options">
                {EXTRA_SERVICES.map(svc => (
                  <label key={svc.value} className={`sp-service-option ${extraServices.includes(svc.value) ? 'sp-service-option--selected' : ''}`}>
                    <input type="checkbox" checked={extraServices.includes(svc.value)} onChange={() => toggleService(svc.value)} />
                    <div className="sp-service-option__text">
                      <span className="sp-service-option__label">{svc.label}</span>
                      <span className="sp-service-option__desc">{svc.desc}</span>
                    </div>
                  </label>
                ))}
              </div>
            </div>
          </div>

          {/* Sidebar summary */}
          <div className="sp-sidebar">
            <div className="sp-card sp-summary-card">
              <div className="sp-section-title">
                <h3>Kargo Özeti</h3>
              </div>
              <div className="sp-summary-rows">
                <div className="sp-summary-row">
                  <span>Sipariş ID</span>
                  <span>#{orderId || '-'}</span>
                </div>
                <div className="sp-summary-row">
                  <span>Kargo Firması</span>
                  <span>{CARGO_COMPANIES.find(c => c.value === cargoCompany)?.label}</span>
                </div>
                <div className="sp-summary-row">
                  <span>Ağırlık</span>
                  <span>{weightKg} kg</span>
                </div>
                <div className="sp-summary-row">
                  <span>Mesafe</span>
                  <span>{distanceKm} km</span>
                </div>
                {extraServices.length > 0 && (
                  <div className="sp-summary-row">
                    <span>Ek Hizmetler</span>
                    <span>{extraServices.map(s => EXTRA_SERVICES.find(e => e.value === s)?.label).join(', ')}</span>
                  </div>
                )}
              </div>
              <button
                className="sp-submit-btn"
                onClick={handleCreateShipment}
                disabled={!orderId || loading || !['ADMIN', 'COURIER'].includes(role)}
                title={!['ADMIN', 'COURIER'].includes(role) ? "Bu işlem için yetkiniz yok" : ""}
              >
                {loading ? <span className="sp-btn-loading"><span className="sp-spinner"></span> Oluşturuluyor...</span> : 'Kargo Oluştur'}
              </button>
            </div>

            {renderShipmentResult(createResponse, showCreateJson, setShowCreateJson)}
          </div>
        </div>
      )}

      {/* Manage Tab */}
      {activeTab === 'manage' && (
        <div className="animate-fade-in">
          <div className="sp-card">
            <div className="sp-section-title">
              <h3>Kargo Durumu ve İşlemler</h3>
            </div>

            <div className="sp-manage-form">
              <div className="sp-field" style={{ maxWidth: '280px' }}>
                <label htmlFor="spShipmentId">Kargo ID</label>
                <input id="spShipmentId" type="number" value={shipmentId} onChange={e => setShipmentId(e.target.value)} placeholder="Örn: 1" />
              </div>
              <div className="sp-manage-buttons">
                <button 
                  className="sp-manage-btn sp-manage-btn--success" 
                  onClick={handleMarkDelivered} 
                  disabled={!shipmentId || loading || !['ADMIN', 'COURIER'].includes(role)}
                  title={!['ADMIN', 'COURIER'].includes(role) ? "Bu işlem için yetkiniz yok" : ""}
                >
                  Teslim Edildi Olarak İşaretle
                </button>
                <button 
                  className="sp-manage-btn sp-manage-btn--warning" 
                  onClick={handleMarkReturned} 
                  disabled={!shipmentId || loading || !['ADMIN', 'COURIER'].includes(role)}
                  title={!['ADMIN', 'COURIER'].includes(role) ? "Bu işlem için yetkiniz yok" : ""}
                >
                  İade Olarak İşaretle
                </button>
              </div>
            </div>

            {manageResponse && (
              <div style={{ marginTop: '1.5rem' }}>
                {renderShipmentResult(manageResponse, showManageJson, setShowManageJson)}
              </div>
            )}
          </div>
        </div>
      )}
    </div>
  );
};

export default ShipmentsPage;
