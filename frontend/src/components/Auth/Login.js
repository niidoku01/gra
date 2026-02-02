import React, { useState, useContext } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { AuthContext } from '../../context/AuthContext';
import './Auth.css';

const Login = () => {
  const [credentials, setCredentials] = useState({ username: '', password: '' });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const { login } = useContext(AuthContext);
  const navigate = useNavigate();

  const handleChange = (e) => {
    setCredentials({ ...credentials, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    const result = await login(credentials.username, credentials.password);
    
    if (result.success) {
      navigate('/dashboard');
    } else {
      setError(result.message || 'Login failed');
    }
    setLoading(false);
  };

  const fillDemoCredentials = (role) => {
    const demoAccounts = {
      admin: { username: 'admin', password: 'admin123' },
      taxpayer: { username: 'taxpayer', password: 'taxpayer123' },
      officer: { username: 'officer', password: 'officer123' }
    };
    setCredentials(demoAccounts[role]);
  };

  return (
    <div className="auth-container">
      <div className="auth-card">
        <h2>UDTMS-GRA Login</h2>
        <p className="subtitle">Unified Digital Tax Management System</p>
        
        <div className="demo-accounts" style={{ marginBottom: '15px', padding: '10px', background: '#f0f8ff', borderRadius: '5px' }}>
          <p style={{ margin: '0 0 8px 0', fontSize: '12px', fontWeight: 'bold' }}>Demo Accounts:</p>
          <div style={{ display: 'flex', gap: '8px', flexWrap: 'wrap' }}>
            <button type="button" onClick={() => fillDemoCredentials('admin')} className="btn" style={{ fontSize: '11px', padding: '5px 10px' }}>
              Admin
            </button>
            <button type="button" onClick={() => fillDemoCredentials('taxpayer')} className="btn" style={{ fontSize: '11px', padding: '5px 10px' }}>
              Taxpayer
            </button>
            <button type="button" onClick={() => fillDemoCredentials('officer')} className="btn" style={{ fontSize: '11px', padding: '5px 10px' }}>
              Officer
            </button>
          </div>
        </div>
        
        {error && <div className="alert alert-error">{error}</div>}
        
        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Username</label>
            <input
              type="text"
              name="username"
              className="form-control"
              value={credentials.username}
              onChange={handleChange}
              required
            />
          </div>

          <div className="form-group">
            <label>Password</label>
            <input
              type="password"
              name="password"
              className="form-control"
              value={credentials.password}
              onChange={handleChange}
              required
            />
          </div>

          <button type="submit" className="btn btn-primary btn-block" disabled={loading}>
            {loading ? 'Logging in...' : 'Login'}
          </button>
        </form>

        <p className="auth-footer">
          Don't have an account? <Link to="/register">Register here</Link>
        </p>
      </div>
    </div>
  );
};

export default Login;
