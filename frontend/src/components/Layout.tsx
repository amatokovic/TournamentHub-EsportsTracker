import { Outlet, NavLink, useNavigate } from 'react-router'
import { useAuth } from '../context/AuthContext'

export default function Layout() {
const { user, token, logout, isAdmin, isGuest } = useAuth()
  const navigate = useNavigate()

  const handleLogout = () => {
    logout()
    navigate('/login')
  }

  return (
    <div>
      <nav className="navbar">
        <div className="nav-brand">TourneyHub</div>
        <div className="nav-links">
          <NavLink to="/" end className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}>
            Početna
          </NavLink>
          <NavLink to="/tournaments" className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}>
            Turniri
          </NavLink>
          {user && !isGuest() && (
            <NavLink to="/teams" className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}>
              Timovi
            </NavLink>
          )}
        </div>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
        {user || token ? (
          <>
            <span style={{ color: '#94a3b8', fontSize: '0.85rem' }}>
              {user?.username}
              {isAdmin() && (
                <span style={{
                  marginLeft: '0.5rem',
                  background: '#1d4ed8',
                  color: '#fff',
                  padding: '2px 8px',
                  borderRadius: '4px',
                  fontSize: '0.75rem'
                }}>
                  ADMIN
                </span>
              )}
              {isGuest() && (
                <span style={{ 
                  marginLeft: '0.5rem', 
                  background: '#64748b', 
                  color: '#fff',
                  padding: '2px 8px', 
                  borderRadius: '4px', 
                  fontSize: '0.75rem' 
                }}>
                  GUEST
                </span>
              )}
            </span>
            <button onClick={handleLogout} className="btn btn-sm btn-delete">
              Odjava
            </button>
          </>
        ) : (
          <NavLink to="/login" className="btn btn-primary btn-sm">
            Prijava
          </NavLink>
        )}
        </div>
      </nav>
      <main className="main-content">
        <Outlet />
      </main>
    </div>
  )
}
