import React, { useState, useEffect } from 'react';
import { taxpayerAPI, filingAPI, paymentAPI } from '../../services/api';

const AdminDashboard = () => {
  const [stats, setStats] = useState({
    totalTaxpayers: 0,
    pendingVerifications: 0,
    totalFilings: 0,
    pendingFilings: 0
  });
  const [taxpayers, setTaxpayers] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchAdminData();
  }, []);

  const fetchAdminData = async () => {
    try {
      const taxpayersRes = await taxpayerAPI.getAll();
      const allTaxpayers = taxpayersRes.data.data || [];
      
      setTaxpayers(allTaxpayers);
      setStats({
        totalTaxpayers: allTaxpayers.length,
        pendingVerifications: allTaxpayers.filter(t => t.verificationStatus === 'PENDING').length,
        totalFilings: 0,
        pendingFilings: 0
      });
    } catch (err) {
      console.error('Failed to load admin data', err);
    } finally {
      setLoading(false);
    }
  };

  const handleVerification = async (id, status) => {
    try {
      await taxpayerAPI.updateVerification(id, status);
      alert(`Taxpayer ${status.toLowerCase()} successfully!`);
      fetchAdminData();
    } catch (err) {
      alert('Failed to update verification status');
    }
  };

  if (loading) return <div className="loading">Loading admin dashboard...</div>;

  return (
    <div className="container">
      <h2>Admin Dashboard</h2>

      <div className="stats-grid">
        <div className="stat-card">
          <h3>Total Taxpayers</h3>
          <p className="stat-number">{stats.totalTaxpayers}</p>
        </div>
        <div className="stat-card">
          <h3>Pending Verifications</h3>
          <p className="stat-number">{stats.pendingVerifications}</p>
        </div>
        <div className="stat-card">
          <h3>Total Filings</h3>
          <p className="stat-number">{stats.totalFilings}</p>
        </div>
        <div className="stat-card">
          <h3>Pending Filings</h3>
          <p className="stat-number">{stats.pendingFilings}</p>
        </div>
      </div>

      <div className="card">
        <h3>Taxpayer Verifications</h3>
        <table className="table">
          <thead>
            <tr>
              <th>TIN</th>
              <th>Business Name</th>
              <th>Type</th>
              <th>Status</th>
              <th>Registration Date</th>
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            {taxpayers.map(taxpayer => (
              <tr key={taxpayer.id}>
                <td>{taxpayer.tin}</td>
                <td>{taxpayer.businessName || 'N/A'}</td>
                <td>{taxpayer.taxpayerType}</td>
                <td>
                  <span className={`status-badge status-${taxpayer.verificationStatus.toLowerCase()}`}>
                    {taxpayer.verificationStatus}
                  </span>
                </td>
                <td>{new Date(taxpayer.createdAt).toLocaleDateString()}</td>
                <td>
                  {taxpayer.verificationStatus === 'PENDING' && (
                    <>
                      <button 
                        onClick={() => handleVerification(taxpayer.id, 'VERIFIED')}
                        className="btn btn-sm btn-success"
                        style={{ marginRight: '5px' }}
                      >
                        Verify
                      </button>
                      <button 
                        onClick={() => handleVerification(taxpayer.id, 'REJECTED')}
                        className="btn btn-sm btn-danger"
                      >
                        Reject
                      </button>
                    </>
                  )}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default AdminDashboard;
