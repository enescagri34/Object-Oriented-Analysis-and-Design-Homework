import apiClient from './apiClient';

const orderApi = {
    createOrder: (data) => apiClient.post('/orders', data),
    getOrderById: (id) => apiClient.get(`/orders/${id}`),
    startPreparing: (id) => apiClient.put(`/orders/${id}/start-preparing`),
    cancelOrder: (id) => apiClient.put(`/orders/${id}/cancel`)
};

export default orderApi;
