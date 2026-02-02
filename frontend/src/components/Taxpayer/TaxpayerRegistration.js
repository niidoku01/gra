import React, { useState, useContext } from 'react';
import { useNavigate } from 'react-router-dom';
import { taxpayerAPI } from '../../services/api';
import { AuthContext } from '../../context/AuthContext';

const TaxpayerRegistration = () => {
  const { user } = useContext(AuthContext);
  const navigate = useNavigate();
  const [formData, setFormData] = useState({
    tin: '',
    businessName: '',
    businessType: '',
    registrationNumber: '',
    address: '',
    city: '',
    region: '',
    postalCode: '',
    taxpayerType: 'INDIVIDUAL'
  });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    try {
      await taxpayerAPI.register(formData);
      alert('Taxpayer registration successful!');
      navigate('/dashboard');
    } catch (err) {
      setError(err.response?.data?.message || 'Registration failed');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container">
      <div className="card">
        <h2>Taxpayer Registration</h2>
        {error && <div className="alert alert-error">{error}</div>}

        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Tax Identification Number (TIN) *</label>
            <input
              type="text"
              name="tin"
              className="form-control"
              value={formData.tin}
              onChange={handleChange}
              required
            />
          </div>

          <div className="form-group">
            <label>Taxpayer Type *</label>
            <select
              name="taxpayerType"
              className="form-control"
              value={formData.taxpayerType}
              onChange={handleChange}
              required
            >
              <option value="INDIVIDUAL">Individual</option>
              <option value="SOLE_PROPRIETOR">Sole Proprietor</option>
              <option value="PARTNERSHIP">Partnership</option>
              <option value="CORPORATION">Corporation</option>
              <option value="NON_PROFIT">Non-Profit</option>
            </select>
          </div>

          <div className="form-group">
            <label>Business Name</label>
            <input
              type="text"
              name="businessName"
              className="form-control"
              value={formData.businessName}
              onChange={handleChange}
            />
          </div>

          <div className="form-group">
            <label>Business Type</label>
            <input
              type="text"
              name="businessType"
              className="form-control"
              value={formData.businessType}
              onChange={handleChange}
            />
          </div>

          <div className="form-group">
            <label>Registration Number</label>
            <input
              type="text"
              name="registrationNumber"
              className="form-control"
              value={formData.registrationNumber}
              onChange={handleChange}
            />
          </div>

          <div className="form-group">
            <label>Address *</label>
            <input
              type="text"
              name="address"
              className="form-control"
              value={formData.address}
              onChange={handleChange}
              required
            />
          </div>

          <div className="form-group">
            <label>City</label>
            <input
              type="text"
              name="city"
              className="form-control"
              value={formData.city}
              onChange={handleChange}
            />
          </div>

          <div className="form-group">
            <label>Region</label>
            <input
              type="text"
              name="region"
              className="form-control"
              value={formData.region}
              onChange={handleChange}
            />
          </div>

          <div className="form-group">
            <label>Postal Code</label>
            <input
              type="text"
              name="postalCode"
              className="form-control"
              value={formData.postalCode}
              onChange={handleChange}
            />
          </div>

          <button type="submit" className="btn btn-primary" disabled={loading}>
            {loading ? 'Registering...' : 'Register Taxpayer'}
          </button>
        </form>
      </div>
    </div>
  );
};

export default TaxpayerRegistration;
