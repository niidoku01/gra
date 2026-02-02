import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { taxpayerAPI, filingAPI } from '../../services/api';

const TaxFilingForm = () => {
  const navigate = useNavigate();
  const [taxpayer, setTaxpayer] = useState(null);
  const [formData, setFormData] = useState({
    taxpayerId: '',
    taxType: 'INCOME_TAX',
    taxPeriod: '',
    dueDate: '',
    grossIncome: '',
    deductions: '',
    taxableIncome: '',
    taxAmount: '',
    notes: ''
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
    const { name, value } = e.target;
    let updatedData = { ...formData, [name]: value };

    // Auto-calculate taxable income
    if (name === 'grossIncome' || name === 'deductions') {
      const gross = parseFloat(name === 'grossIncome' ? value : formData.grossIncome) || 0;
      const deduct = parseFloat(name === 'deductions' ? value : formData.deductions) || 0;
      updatedData.taxableIncome = (gross - deduct).toFixed(2);
      
      // Simple tax calculation (flat 15%)
      updatedData.taxAmount = (updatedData.taxableIncome * 0.15).toFixed(2);
    }

    setFormData(updatedData);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    try {
      await filingAPI.create(formData);
      alert('Tax filing created successfully!');
      navigate('/filing/list');
    } catch (err) {
      setError(err.response?.data?.message || 'Filing creation failed');
    } finally {
      setLoading(false);
    }
  };

  if (!taxpayer) {
    return (
      <div className="container">
        <div className="alert alert-error">
          Please register as a taxpayer before creating a tax filing.
        </div>
      </div>
    );
  }

  return (
    <div className="container">
      <div className="card">
        <h2>New Tax Filing</h2>
        {error && <div className="alert alert-error">{error}</div>}

        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Tax Type *</label>
            <select
              name="taxType"
              className="form-control"
              value={formData.taxType}
              onChange={handleChange}
              required
            >
              <option value="INCOME_TAX">Income Tax</option>
              <option value="VAT">VAT</option>
              <option value="CORPORATE_TAX">Corporate Tax</option>
              <option value="WITHHOLDING_TAX">Withholding Tax</option>
              <option value="PROPERTY_TAX">Property Tax</option>
            </select>
          </div>

          <div className="form-group">
            <label>Tax Period *</label>
            <input
              type="text"
              name="taxPeriod"
              className="form-control"
              placeholder="e.g., 2026-Q1 or 2026"
              value={formData.taxPeriod}
              onChange={handleChange}
              required
            />
          </div>

          <div className="form-group">
            <label>Due Date *</label>
            <input
              type="date"
              name="dueDate"
              className="form-control"
              value={formData.dueDate}
              onChange={handleChange}
              required
            />
          </div>

          <div className="form-group">
            <label>Gross Income (GHS) *</label>
            <input
              type="number"
              step="0.01"
              name="grossIncome"
              className="form-control"
              value={formData.grossIncome}
              onChange={handleChange}
              required
            />
          </div>

          <div className="form-group">
            <label>Deductions (GHS) *</label>
            <input
              type="number"
              step="0.01"
              name="deductions"
              className="form-control"
              value={formData.deductions}
              onChange={handleChange}
              required
            />
          </div>

          <div className="form-group">
            <label>Taxable Income (GHS)</label>
            <input
              type="number"
              step="0.01"
              name="taxableIncome"
              className="form-control"
              value={formData.taxableIncome}
              readOnly
            />
          </div>

          <div className="form-group">
            <label>Tax Amount (GHS)</label>
            <input
              type="number"
              step="0.01"
              name="taxAmount"
              className="form-control"
              value={formData.taxAmount}
              readOnly
            />
          </div>

          <div className="form-group">
            <label>Notes</label>
            <textarea
              name="notes"
              className="form-control"
              rows="3"
              value={formData.notes}
              onChange={handleChange}
            />
          </div>

          <button type="submit" className="btn btn-success" disabled={loading}>
            {loading ? 'Creating...' : 'Create Filing'}
          </button>
        </form>
      </div>
    </div>
  );
};

export default TaxFilingForm;
