import axios from 'axios';

const apiClient = axios.create({
    baseURL: 'http://localhost:8080/api',
    headers: {
        'Content-Type': 'application/json'
    }
});

apiClient.interceptors.request.use(config => {
    const userStr = localStorage.getItem('currentUser');
    if (userStr) {
        try {
            const user = JSON.parse(userStr);
            if (user.id) config.headers['X-User-Id'] = user.id;
            if (user.role) config.headers['X-User-Role'] = user.role;
        } catch (e) {
            console.error('Kullanıcı bilgisi okunamadı', e);
        }
    }
    return config;
}, error => {
    return Promise.reject(error);
});

export default apiClient;
