import React, { useContext } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { AuthContext } from '../../context/AuthContext';
import './Navbar.css';

const Navbar = () => {
  const { user, logout } = useContext(AuthContext);
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  if (!user) return null;

  return (
    <nav className="navbar">
      <div className="nav-container">
        <Link to="/dashboard" className="nav-brand">
          <img src="/logo.svg" alt="GRA" className="nav-logo" />
          UDTMS
        </Link>

        <ul className="nav-menu">
          <li><Link to="/dashboard">Dashboard</Link></li>
          
          {user.roles?.includes('ROLE_TAXPAYER') && (
            <>
              <li><Link to="/filing/new">New Filing</Link></li>
              <li><Link to="/payment/new">Make Payment</Link></li>
            </>
          )}
          
          {(user.roles?.includes('ROLE_TAX_OFFICER') || user.roles?.includes('ROLE_ADMIN')) && (
            <li><Link to="/compliance">Compliance</Link></li>
          )}

          {user.roles?.includes('ROLE_ADMIN') && (
            <li><Link to="/admin">Admin</Link></li>
          )}

          <li className="user-menu">
            <span className="user-name">{user.username}</span>
            <button onClick={handleLogout} className="btn btn-sm">Logout</button>
          </li>
        </ul>
      </div>
    </nav>
  );
};

export default Navbar;
