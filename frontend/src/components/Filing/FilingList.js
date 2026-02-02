import React, { useState, useEffect } from 'react';
import { taxpayerAPI, filingAPI } from '../../services/api';

const FilingList = () => {
  const [filings, setFilings] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    fetchFilings();
  }, []);

  const fetchFilings = async () => {
    try {
      const profileRes = await taxpayerAPI.getProfile();
      const taxpayer = profileRes.data.data;

      if (taxpayer) {
        const filingsRes = await filingAPI.getByTaxpayer(taxpayer.id);
        setFilings(filingsRes.data.data || []);
      }
    } catch (err) {
      setError('Failed to load filings');
    } finally {
      setLoading(false);
    }
  };

  const handleSubmit = async (id) => {
    if (window.confirm('Are you sure you want to submit this filing?')) {
      try {
        await filingAPI.submit(id);
        alert('Filing submitted successfully!');
        fetchFilings();
      } catch (err) {
        alert('Failed to submit filing');
      }
    }
  };

  if (loading) return <div className="loading">Loading filings...</div>;

  return (
    <div className="container">
      <h2>My Tax Filings</h2>
      {error && <div className="alert alert-error">{error}</div>}

      {filings.length === 0 ? (
        <div className="alert alert-info">No tax filings found. Create your first filing!</div>
      ) : (
        <table className="table">
          <thead>
            <tr>
              <th>Filing Number</th>
              <th>Tax Type</th>
              <th>Period</th>
              <th>Gross Income</th>
              <th>Tax Amount</th>
              <th>Status</th>
              <th>Due Date</th>
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            {filings.map(filing => (
              <tr key={filing.id}>
                <td>{filing.filingNumber}</td>
                <td>{filing.taxType}</td>
                <td>{filing.taxPeriod}</td>
                <td>GHS {filing.grossIncome?.toLocaleString()}</td>
                <td>GHS {filing.taxAmount?.toLocaleString()}</td>
                <td>
                  <span className={`status-badge status-${filing.status.toLowerCase()}`}>
                    {filing.status}
                  </span>
                </td>
                <td>{new Date(filing.dueDate).toLocaleDateString()}</td>
                <td>
                  {filing.status === 'DRAFT' && (
                    <button 
                      onClick={() => handleSubmit(filing.id)}
                      className="btn btn-sm btn-success"
                    >
                      Submit
                    </button>
                  )}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
};

export default FilingList;
