import apiClient from './apiClient';

const paymentApi = {
    pay: (data) => apiClient.post('/payments/pay', data)
};

export default paymentApi;
