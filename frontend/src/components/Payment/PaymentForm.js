import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { taxpayerAPI, paymentAPI } from '../../services/api';

const PaymentForm = () => {
  const navigate = useNavigate();
  const [taxpayer, setTaxpayer] = useState(null);
  const [formData, setFormData] = useState({
    taxpayerId: '',
    taxFilingId: '',
    amount: '',
    paymentMethod: 'BANK_TRANSFER',
    description: ''
  });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    fetchTaxpayer();
  }, []);

  const fetchTaxpayer = async () => {
    try {
      const res = await taxpayerAPI.getProfile();
      const data = res.data.data;
      setTaxpayer(data);
      setFormData({ ...formData, taxpayerId: data.id });
    } catch (err) {
      setError('Please register as a taxpayer first');
    }
  };

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    try {
      const createRes = await paymentAPI.create(formData);
      const payment = createRes.data.data;
      
      // Automatically process the payment
      await paymentAPI.process(payment.id);
      
      alert('Payment processed successfully!');
      navigate('/payment/list');
    } catch (err) {
      setError(err.response?.data?.message || 'Payment processing failed');
    } finally {
      setLoading(false);
    }
  };

  if (!taxpayer) {
    return (
      <div className="container">
        <div className="alert alert-error">
          Please register as a taxpayer before making a payment.
        </div>
      </div>
    );
  }

  return (
    <div className="container">
      <div className="card">
        <h2>Make Payment</h2>
        {error && <div className="alert alert-error">{error}</div>}

        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Amount (GHS) *</label>
            <input
              type="number"
              step="0.01"
              name="amount"
              className="form-control"
              value={formData.amount}
              onChange={handleChange}
              required
            />
          </div>

          <div className="form-group">
            <label>Payment Method *</label>
            <select
              name="paymentMethod"
              className="form-control"
              value={formData.paymentMethod}
              onChange={handleChange}
              required
            >
              <option value="BANK_TRANSFER">Bank Transfer</option>
              <option value="MOBILE_MONEY">Mobile Money</option>
              <option value="CREDIT_CARD">Credit Card</option>
              <option value="DEBIT_CARD">Debit Card</option>
            </select>
          </div>

          <div className="form-group">
            <label>Description</label>
            <textarea
              name="description"
              className="form-control"
              rows="3"
              value={formData.description}
              onChange={handleChange}
              placeholder="Payment description or notes"
            />
          </div>

          <button type="submit" className="btn btn-success" disabled={loading}>
            {loading ? 'Processing...' : 'Make Payment'}
          </button>
        </form>
      </div>
    </div>
  );
};

export default PaymentForm;
