import apiClient from './apiClient';

const productApi = {
    getProducts: () => apiClient.get('/products')
};

export default productApi;
