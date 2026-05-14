import React from 'react';

const StatusBadge = ({ status }) => {
  const getStatusClass = (status) => {
    if (!status) return '';
    const s = status.toUpperCase();
    
    switch (s) {
      case 'PENDING': return 'status-pending';
      case 'APPROVED': return 'status-approved';
      case 'PREPARING': return 'status-preparing';
      case 'SHIPPED': return 'status-shipped';
      case 'DELIVERED': return 'status-delivered';
      case 'CANCELLED': return 'status-cancelled';
      case 'RETURNED': return 'status-returned';
      case 'ACTIVE': return 'status-active';
      case 'INACTIVE': return 'status-inactive';
      case 'COMPLETED': return 'status-delivered';
      case 'SUCCESS': return 'status-delivered';
      case 'ERROR': return 'status-cancelled';
      default: return '';
    }
  };

  const getStatusLabel = (status) => {
    if (!status) return 'Bilinmiyor';
    const s = status.toUpperCase();
    switch (s) {
      case 'PENDING': return 'Beklemede';
      case 'APPROVED': return 'Onaylandı';
      case 'PREPARING': return 'Hazırlanıyor';
      case 'SHIPPED': return 'Kargoda';
      case 'DELIVERED': return 'Teslim Edildi';
      case 'CANCELLED': return 'İptal Edildi';
      case 'RETURNED': return 'İade Edildi';
      case 'ACTIVE': return 'Aktif';
      case 'INACTIVE': return 'Pasif';
      case 'COMPLETED': return 'Tamamlandı';
      case 'SUCCESS': return 'Başarılı';
      case 'ERROR': return 'Başarısız';
      default: return status;
    }
  };

  return (
    <span className={`status-badge ${getStatusClass(status)}`}>
      {getStatusLabel(status)}
    </span>
  );
};

export default StatusBadge;
