import React from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import Login from './components/Auth/Login';
import Register from './components/Auth/Register';
import Dashboard from './components/Dashboard/Dashboard';
import TaxpayerRegistration from './components/Taxpayer/TaxpayerRegistration';
import TaxFilingForm from './components/Filing/TaxFilingForm';
import FilingList from './components/Filing/FilingList';
import PaymentForm from './components/Payment/PaymentForm';
import PaymentList from './components/Payment/PaymentList';
import ComplianceMonitor from './components/Compliance/ComplianceMonitor';
import AdminDashboard from './components/Admin/AdminDashboard';
import Navbar from './components/Layout/Navbar';
import { AuthProvider } from './context/AuthContext';
import PrivateRoute from './components/Auth/PrivateRoute';

function App() {
  return (
    <AuthProvider>
      <Router>
        <div className="App">
          <Navbar />
          <Routes>
            <Route path="/login" element={<Login />} />
            <Route path="/register" element={<Register />} />
            <Route path="/" element={<Navigate to="/dashboard" />} />
            
            <Route path="/dashboard" element={
              <PrivateRoute>
                <Dashboard />
              </PrivateRoute>
            } />
            
            <Route path="/taxpayer/register" element={
              <PrivateRoute>
                <TaxpayerRegistration />
              </PrivateRoute>
            } />
            
            <Route path="/filing/new" element={
              <PrivateRoute>
                <TaxFilingForm />
              </PrivateRoute>
            } />
            
            <Route path="/filing/list" element={
              <PrivateRoute>
                <FilingList />
              </PrivateRoute>
            } />
            
            <Route path="/payment/new" element={
              <PrivateRoute>
                <PaymentForm />
              </PrivateRoute>
            } />
            
            <Route path="/payment/list" element={
              <PrivateRoute>
                <PaymentList />
              </PrivateRoute>
            } />
            
            <Route path="/compliance" element={
              <PrivateRoute>
                <ComplianceMonitor />
              </PrivateRoute>
            } />
            
            <Route path="/admin" element={
              <PrivateRoute>
                <AdminDashboard />
              </PrivateRoute>
            } />
          </Routes>
        </div>
      </Router>
    </AuthProvider>
  );
}

export default App;
