import apiClient from './apiClient';

const stockApi = {
    getStockByProductId: (productId) => apiClient.get(`/stocks/product/${productId}`),
    updateStock: (data) => apiClient.put('/stocks', data)
};

export default stockApi;
