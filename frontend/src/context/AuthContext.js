import React, { createContext, useState, useEffect } from 'react';
import axios from 'axios';

export const AuthContext = createContext();

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const token = localStorage.getItem('token');
    const userData = localStorage.getItem('user');
    
    if (token && userData) {
      setUser(JSON.parse(userData));
      axios.defaults.headers.common['Authorization'] = `Bearer ${token}`;
    }
    setLoading(false);
  }, []);

  const login = async (username, password) => {
    // Demo accounts for when backend is not available
    const demoAccounts = {
      admin: { 
        id: 1, 
        username: 'admin', 
        password: 'admin123', 
        email: 'admin@gra.gov.gh', 
        roles: ['ROLE_ADMIN', 'ROLE_TAX_OFFICER'] 
      },
      taxpayer: { 
        id: 2, 
        username: 'taxpayer', 
        password: 'taxpayer123', 
        email: 'taxpayer@example.com', 
        roles: ['ROLE_TAXPAYER'] 
      },
      officer: { 
        id: 3, 
        username: 'officer', 
        password: 'officer123', 
        email: 'officer@gra.gov.gh', 
        roles: ['ROLE_TAX_OFFICER'] 
      }
    };

    try {
      const response = await axios.post('/api/auth/login', { username, password });
      
      if (response.data.success) {
        const { token, id, username: name, email, roles } = response.data.data;
        const userData = { id, username: name, email, roles };
        
        localStorage.setItem('token', token);
        localStorage.setItem('user', JSON.stringify(userData));
        axios.defaults.headers.common['Authorization'] = `Bearer ${token}`;
        
        setUser(userData);
        return { success: true };
      }
      return { success: false, message: response.data.message };
    } catch (error) {
      // Demo mode fallback when backend is not available
      console.log('Backend unavailable, using demo mode');
      const demoAccount = demoAccounts[username];
      
      if (demoAccount && demoAccount.password === password) {
        const userData = {
          id: demoAccount.id,
          username: demoAccount.username,
          email: demoAccount.email,
          roles: demoAccount.roles
        };
        
        localStorage.setItem('token', 'demo-token-' + username);
        localStorage.setItem('user', JSON.stringify(userData));
        localStorage.setItem('demoMode', 'true');
        
        setUser(userData);
        return { success: true };
      }
      
      return { 
        success: false, 
        message: 'Invalid demo credentials. Use admin/admin123, taxpayer/taxpayer123, or officer/officer123' 
      };
    }
  };

  const register = async (userData) => {
    try {
      const response = await axios.post('/api/auth/register', userData);
      return { 
        success: response.data.success, 
        message: response.data.message 
      };
    } catch (error) {
      return { 
        success: false, 
        message: error.response?.data?.message || 'Registration failed' 
      };
    }
  };

  const logout = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    delete axios.defaults.headers.common['Authorization'];
    setUser(null);
  };

  const hasRole = (role) => {
    return user?.roles?.includes(role) || false;
  };

  return (
    <AuthContext.Provider value={{ user, login, register, logout, hasRole, loading }}>
      {children}
    </AuthContext.Provider>
  );
};
