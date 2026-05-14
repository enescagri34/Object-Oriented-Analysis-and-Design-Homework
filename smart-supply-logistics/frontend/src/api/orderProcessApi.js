import apiClient from './apiClient';

const orderProcessApi = {
    createAndPay: (data) => apiClient.post('/order-process/create-and-pay', data)
};

export default orderProcessApi;
