import React, { useState, useEffect } from 'react';
import { taxpayerAPI, paymentAPI } from '../../services/api';

const PaymentList = () => {
  const [payments, setPayments] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    fetchPayments();
  }, []);

  const fetchPayments = async () => {
    try {
      const profileRes = await taxpayerAPI.getProfile();
      const taxpayer = profileRes.data.data;

      if (taxpayer) {
        const paymentsRes = await paymentAPI.getByTaxpayer(taxpayer.id);
        setPayments(paymentsRes.data.data || []);
      }
    } catch (err) {
      setError('Failed to load payments');
    } finally {
      setLoading(false);
    }
  };

  if (loading) return <div className="loading">Loading payments...</div>;

  return (
    <div className="container">
      <h2>Payment History</h2>
      {error && <div className="alert alert-error">{error}</div>}

      {payments.length === 0 ? (
        <div className="alert alert-info">No payments found.</div>
      ) : (
        <table className="table">
          <thead>
            <tr>
              <th>Reference</th>
              <th>Amount</th>
              <th>Method</th>
              <th>Status</th>
              <th>Transaction ID</th>
              <th>Date</th>
            </tr>
          </thead>
          <tbody>
            {payments.map(payment => (
              <tr key={payment.id}>
                <td>{payment.paymentReference}</td>
                <td>GHS {payment.amount?.toLocaleString()}</td>
                <td>{payment.paymentMethod}</td>
                <td>
                  <span className={`status-badge status-${payment.paymentStatus.toLowerCase()}`}>
                    {payment.paymentStatus}
                  </span>
                </td>
                <td>{payment.transactionId || 'N/A'}</td>
                <td>{new Date(payment.createdAt).toLocaleDateString()}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
};

export default PaymentList;
