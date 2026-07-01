import { Navigate, Outlet } from 'react-router'
import { isAuthenticated, getUserRoles } from '../services/authService'

interface ProtectedRouteProps {
  allowedRoles?: string[]
  deniedRoles?: string[]
}

export default function ProtectedRoute({ allowedRoles, deniedRoles }: ProtectedRouteProps) {
  if (!isAuthenticated()) {
    return <Navigate to="/login" replace />
  }

  const userRoles = getUserRoles()

  if (deniedRoles && deniedRoles.some(r => userRoles.includes(r))) {
    return <Navigate to="/" replace />
  }

  if (allowedRoles) {
    const hasRole = allowedRoles.some(r => userRoles.includes(r))
    if (!hasRole) {
      return <Navigate to="/" replace />
    }
  }

  return <Outlet />
}
