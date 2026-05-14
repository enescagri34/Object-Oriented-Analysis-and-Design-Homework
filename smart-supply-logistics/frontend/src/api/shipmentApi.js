import apiClient from './apiClient';

const shipmentApi = {
    createShipment: (data) => apiClient.post('/shipments', data),
    markDelivered: (id) => apiClient.put(`/shipments/${id}/delivered`),
    markReturned: (id) => apiClient.put(`/shipments/${id}/returned`)
};

export default shipmentApi;
