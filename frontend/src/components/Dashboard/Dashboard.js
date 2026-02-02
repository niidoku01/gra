import React, { useState, useEffect, useContext } from 'react';
import { Link } from 'react-router-dom';
import { AuthContext } from '../../context/AuthContext';
import { taxpayerAPI, filingAPI, paymentAPI } from '../../services/api';
import './Dashboard.css';

const Dashboard = () => {
  const { user } = useContext(AuthContext);
  const [stats, setStats] = useState({
    totalFilings: 0,
    pendingFilings: 0,
    totalPayments: 0,
    taxpayerStatus: 'Not Registered'
  });
  const [recentFilings, setRecentFilings] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchDashboardData();
  }, []);

  const fetchDashboardData = async () => {
    const isDemoMode = localStorage.getItem('demoMode') === 'true';
    
    try {
      // Get taxpayer profile
      const profileRes = await taxpayerAPI.getProfile();
      const taxpayer = profileRes.data.data;

      if (taxpayer) {
        // Get filings
        const filingsRes = await filingAPI.getByTaxpayer(taxpayer.id);
        const filings = filingsRes.data.data || [];
        
        // Get total payments
        const paymentsRes = await paymentAPI.getTotalByTaxpayer(taxpayer.id);
        const totalPayments = paymentsRes.data.data || 0;

        setStats({
          totalFilings: filings.length,
          pendingFilings: filings.filter(f => f.status === 'SUBMITTED' || f.status === 'UNDER_REVIEW').length,
          totalPayments: totalPayments,
          taxpayerStatus: taxpayer.verificationStatus
        });

        setRecentFilings(filings.slice(0, 5));
      }
    } catch (error) {
      console.error('Error fetching dashboard data:', error);
      
      // Demo mode fallback data
      if (isDemoMode) {
        const demoFilings = [
          {
            id: 1,
            filingNumber: 'TF-2026-001',
            taxType: 'INCOME_TAX',
            taxPeriod: '2025 Q4',
            taxAmount: 15000,
            status: 'APPROVED',
            createdAt: '2025-12-15'
          },
          {
            id: 2,
            filingNumber: 'TF-2026-002',
            taxType: 'VAT',
            taxPeriod: 'January 2026',
            taxAmount: 8500,
            status: 'SUBMITTED',
            createdAt: '2026-01-20'
          },
          {
            id: 3,
            filingNumber: 'TF-2026-003',
            taxType: 'CORPORATE_TAX',
            taxPeriod: '2025',
            taxAmount: 45000,
            status: 'UNDER_REVIEW',
            createdAt: '2026-01-28'
          }
        ];

        setStats({
          totalFilings: 12,
          pendingFilings: 2,
          totalPayments: 125000,
          taxpayerStatus: 'VERIFIED'
        });

        setRecentFilings(demoFilings);
      }
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return <div className="loading">Loading dashboard...</div>;
  }

  const isDemoMode = localStorage.getItem('demoMode') === 'true';

  return (
    <div className="container dashboard">
      <div style={{ 
        display: 'flex', 
        justifyContent: 'space-between', 
        alignItems: 'center', 
        marginBottom: '30px',
        padding: '20px',
        background: 'linear-gradient(135deg, #1a5f3f 0%, #2d8659 100%)',
        borderRadius: '12px',
        color: 'white',
        boxShadow: '0 4px 6px rgba(0,0,0,0.1)'
      }}>
        <div style={{ display: 'flex', alignItems: 'center' }}>
    
          <div>
            <h1 style={{ margin: '0 0 5px 0', color: 'white', fontSize: '28px' }}> Dashboard</h1>
            <p className="welcome" style={{ margin: 0, color: '#ffd700' }}>
              Welcome back, {user.username}! {isDemoMode && <span style={{ color: '#ff9800', fontSize: '14px' }}></span>}
            </p>
          </div>
        </div>
      </div>

      <div className="stats-grid">
        <div className="stat-card" style={{ background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)', color: 'white' }}>
          <h3>Total Filings</h3>
          <p className="stat-number">{stats.totalFilings}</p>
          <small>All time submissions</small>
        </div>
        <div className="stat-card" style={{ background: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)', color: 'white' }}>
          <h3>Pending Filings</h3>
          <p className="stat-number">{stats.pendingFilings}</p>
          <small>Awaiting review</small>
        </div>
        <div className="stat-card" style={{ background: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)', color: 'white' }}>
          <h3>Total Payments</h3>
          <p className="stat-number">GHS {stats.totalPayments.toLocaleString()}</p>
          <small>Cumulative payments</small>
        </div>
        <div className="stat-card" style={{ background: 'linear-gradient(135deg, #43e97b 0%, #38f9d7 100%)', color: 'white' }}>
          <h3>Status</h3>
          <p className="stat-status" style={{ fontSize: '18px', fontWeight: 'bold' }}>{stats.taxpayerStatus}</p>
          <small>Verification status</small>
        </div>
      </div>

      <div className="quick-actions">
        <h2>Quick Actions</h2>
        <div className="action-buttons">
          {stats.taxpayerStatus === 'Not Registered' && (
            <Link to="/taxpayer/register" className="btn btn-primary">
              📝 Register as Taxpayer
            </Link>
          )}
          {stats.taxpayerStatus !== 'Not Registered' && (
            <Link to="/taxpayer/edit" className="btn btn-primary">
              ✏️ Edit Profile
            </Link>
          )}
          <Link to="/filing/new" className="btn btn-success">
            📄 New Tax Filing
          </Link>
          <Link to="/payment/new" className="btn btn-success">
            💳 Make Payment
          </Link>
          <Link to="/filing/list" className="btn btn-primary">
            📋 View All Filings
          </Link>
          <Link to="/payment/list" className="btn btn-primary">
            💰 Payment History
          </Link>
        </div>
      </div>

      {recentFilings.length > 0 && (
        <div className="recent-filings">
          <h2>Recent Tax Filings</h2>
          <table className="table">
            <thead>
              <tr>
                <th>Filing Number</th>
                <th>Tax Type</th>
                <th>Period</th>
                <th>Amount</th>
                <th>Status</th>
                <th>Date</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {recentFilings.map(filing => (
                <tr key={filing.id}>
                  <td>{filing.filingNumber}</td>
                  <td>{filing.taxType}</td>
                  <td>{filing.taxPeriod}</td>
                  <td>GHS {filing.taxAmount?.toLocaleString()}</td>
                  <td>
                    <span className={`status-badge status-${filing.status.toLowerCase()}`}>
                      {filing.status}
                    </span>
                  </td>
                  <td>{new Date(filing.createdAt).toLocaleDateString()}</td>
                  <td>
                    <div style={{ display: 'flex', gap: '5px' }}>
                      <Link to={`/filing/edit/${filing.id}`} className="btn btn-sm" style={{ padding: '5px 10px', fontSize: '12px', background: '#4facfe', color: 'white' }}>
                        ✏️ Edit
                      </Link>
                      <button className="btn btn-sm" style={{ padding: '5px 10px', fontSize: '12px', background: '#43e97b', color: 'white' }}>
                        👁️ View
                      </button>
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
};

export default Dashboard;
