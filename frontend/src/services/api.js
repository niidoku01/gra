import axios from 'axios';

const API_BASE_URL = '/api';

// Configure axios defaults
axios.defaults.baseURL = API_BASE_URL;
axios.defaults.headers.common['Content-Type'] = 'application/json';

// Interceptor for handling token from localStorage
axios.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Interceptor for handling responses
axios.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token');
      localStorage.removeItem('user');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

// Auth API
export const authAPI = {
  login: (credentials) => axios.post('/auth/login', credentials),
  register: (userData) => axios.post('/auth/register', userData),
};

// Taxpayer API
export const taxpayerAPI = {
  register: (data) => axios.post('/taxpayer/register', data),
  getProfile: () => axios.get('/taxpayer/profile'),
  getById: (id) => axios.get(`/taxpayer/${id}`),
  getByTin: (tin) => axios.get(`/taxpayer/tin/${tin}`),
  getAll: () => axios.get('/taxpayer/all'),
  updateVerification: (id, status) => 
    axios.put(`/taxpayer/${id}/verification-status?status=${status}`),
};

// Tax Filing API
export const filingAPI = {
  create: (data) => axios.post('/filing/create', data),
  submit: (id) => axios.post(`/filing/${id}/submit`),
  getById: (id) => axios.get(`/filing/${id}`),
  getByTaxpayer: (taxpayerId) => axios.get(`/filing/taxpayer/${taxpayerId}`),
  getByStatus: (status) => axios.get(`/filing/status/${status}`),
  getOverdue: () => axios.get('/filing/overdue'),
  updateStatus: (id, status) => axios.put(`/filing/${id}/status?status=${status}`),
};

// Payment API
export const paymentAPI = {
  create: (data) => axios.post('/payment/create', data),
  process: (id) => axios.post(`/payment/${id}/process`),
  getById: (id) => axios.get(`/payment/${id}`),
  getByTaxpayer: (taxpayerId) => axios.get(`/payment/taxpayer/${taxpayerId}`),
  getTotalByTaxpayer: (taxpayerId) => axios.get(`/payment/taxpayer/${taxpayerId}/total`),
  getByStatus: (status) => axios.get(`/payment/status/${status}`),
};

// Compliance API
export const complianceAPI = {
  performCheck: (taxpayerId, complianceType) => 
    axios.post(`/compliance/check/${taxpayerId}?complianceType=${complianceType}`),
  getByTaxpayer: (taxpayerId) => axios.get(`/compliance/taxpayer/${taxpayerId}`),
  getNonCompliant: () => axios.get('/compliance/non-compliant'),
};

export default axios;
