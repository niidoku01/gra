import React, { useState, useEffect } from 'react';
import { taxpayerAPI, complianceAPI } from '../../services/api';

const ComplianceMonitor = () => {
  const [records, setRecords] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchComplianceRecords();
  }, []);

  const fetchComplianceRecords = async () => {
    try {
      const nonCompliantRes = await complianceAPI.getNonCompliant();
      setRecords(nonCompliantRes.data.data || []);
    } catch (err) {
      console.error('Failed to load compliance records', err);
    } finally {
      setLoading(false);
    }
  };

  if (loading) return <div className="loading">Loading compliance data...</div>;

  return (
    <div className="container">
      <h2>Compliance Monitoring</h2>
      
      <div className="card">
        <h3>Non-Compliant Taxpayers</h3>
        {records.length === 0 ? (
          <p>No non-compliant records found.</p>
        ) : (
          <table className="table">
            <thead>
              <tr>
                <th>Taxpayer ID</th>
                <th>Type</th>
                <th>Status</th>
                <th>Score</th>
                <th>Check Date</th>
                <th>Findings</th>
              </tr>
            </thead>
            <tbody>
              {records.map(record => (
                <tr key={record.id}>
                  <td>{record.taxpayer?.id}</td>
                  <td>{record.complianceType}</td>
                  <td>
                    <span className={`status-badge status-${record.status.toLowerCase()}`}>
                      {record.status}
                    </span>
                  </td>
                  <td>{record.score}/100</td>
                  <td>{new Date(record.checkDate).toLocaleDateString()}</td>
                  <td>{record.findings}</td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>
    </div>
  );
};

export default ComplianceMonitor;
