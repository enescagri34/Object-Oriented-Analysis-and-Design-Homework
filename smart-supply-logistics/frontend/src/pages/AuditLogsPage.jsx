import React, { useState, useEffect } from 'react';
import apiClient from '../api/apiClient';
import PageHeader from '../components/PageHeader';
import AlertMessage from '../components/AlertMessage';
import './AuditLogsPage.css';

const AuditLogsPage = () => {
  const [logs, setLogs] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    fetchLogs();
  }, []);

  const fetchLogs = async () => {
    try {
      const response = await apiClient.get('/audit-logs');
      setLogs(response.data);
    } catch (err) {
      setError(err.response?.data?.message || 'Sistem kayıtları yüklenemedi.');
    } finally {
      setLoading(false);
    }
  };

  const formatDate = (dateString) => {
    if (!dateString) return '-';
    return new Date(dateString).toLocaleString('tr-TR');
  };

  return (
    <div className="audit-logs-page">
      <PageHeader
        title="Sistem Kayıtları"
        subtitle="Sistemde gerçekleştirilen kritik işlemleri ve yetkisiz erişim denemelerini takip edin."
      />

      {error && <AlertMessage type="error" message={error} />}

      {loading ? (
        <div style={{ textAlign: 'center', padding: '2rem' }}>Yükleniyor...</div>
      ) : (
        <div className="audit-table-container animate-fade-in">
          <table className="audit-table">
            <thead>
              <tr>
                <th>Tarih</th>
                <th>İşlem Tipi</th>
                <th>Açıklama</th>
                <th>Kullanıcı ID</th>
                <th>Rol</th>
              </tr>
            </thead>
            <tbody>
              {logs.length === 0 ? (
                <tr>
                  <td colSpan="5" style={{ textAlign: 'center', padding: '2rem' }}>Kayıt bulunamadı.</td>
                </tr>
              ) : (
                logs.map(log => (
                  <tr key={log.id}>
                    <td style={{ whiteSpace: 'nowrap' }}>{formatDate(log.createdAt)}</td>
                    <td className="audit-action">{log.action}</td>
                    <td>{log.detail}</td>
                    <td>{log.userId || '-'}</td>
                    <td>
                      {log.userRole ? (
                        <span className={`audit-role ${log.userRole}`}>{log.userRole}</span>
                      ) : '-'}
                    </td>
                  </tr>
                ))
              )}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
};

export default AuditLogsPage;
