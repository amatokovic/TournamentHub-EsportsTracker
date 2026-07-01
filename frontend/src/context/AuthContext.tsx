import { createContext, useContext, useState, useEffect } from 'react'
import type { ReactNode } from 'react'
import { getToken, logout as serviceLogout, getDecodedToken } from '../services/authService.ts'

interface AuthUser {
  username: string
  roles: string[]
}

interface AuthContextType {
  user: AuthUser | null
  token: string | null
  login: (token: string) => void
  logout: () => void
  isAdmin: () => boolean
  isGuest: () => boolean
}

const AuthContext = createContext<AuthContextType | null>(null)

export function AuthProvider({ children }: { children: ReactNode }) {
  const [token, setToken] = useState<string | null>(getToken())
  const [user, setUser] = useState<AuthUser | null>(null)

  useEffect(() => {
    if (token) {
      const decoded = getDecodedToken(token)
      if (decoded) {
        setUser({
          username: decoded.sub,
          roles: decoded.roles ?? [],
        })
      }
    } else {
      setUser(null)
    }
  }, [token])

  const login = (newToken: string) => {
    localStorage.setItem('accessToken', newToken)
    setToken(newToken)
  }

  const logout = () => {
    serviceLogout()
    setToken(null)
    setUser(null)
  }

  const isAdmin = () => {
    const currentToken = getToken()
    if (!currentToken) return false
    const decoded = getDecodedToken(currentToken)
    return decoded?.roles?.includes('ROLE_ADMIN') ?? false
  }

  const isGuest = () => {
    return user?.roles.includes('ROLE_GUEST') ?? false
  }

  return (
    <AuthContext.Provider value={{ user, token, login, logout, isAdmin, isGuest }}>
      {children}
    </AuthContext.Provider>
  )
}

export function useAuth() {
  const ctx = useContext(AuthContext)
  if (!ctx) throw new Error('useAuth mora biti unutar AuthProvider')
  return ctx
}
