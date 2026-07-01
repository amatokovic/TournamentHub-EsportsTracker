import axios from 'axios'

const API_URL = 'http://localhost:8080/api/auth'

export const login = async (username: string, password: string): Promise<string> => {
  const response = await axios.post(`${API_URL}/login`, { username, password })
  const token = response.data.accessToken
  localStorage.setItem('accessToken', token)
  return token
}

export const logout = (): void => {
  localStorage.removeItem('accessToken')
}

export const getToken = (): string | null => {
  return localStorage.getItem('accessToken')
}

export const isAuthenticated = (): boolean => {
  const token = getToken()
  if (!token) return false

  const decoded = getDecodedToken(token)
  if (!decoded) return false

  const now = Math.floor(Date.now() / 1000)
  return decoded.exp > now
}

export interface DecodedToken {
  sub: string
  roles: string[]
  exp: number
  iat: number
}

export const getDecodedToken = (token: string): DecodedToken | null => {
  try {
    const payload = token.split('.')[1]
    const decoded = JSON.parse(atob(payload))
    return decoded as DecodedToken
  } catch {
    return null
  }
}

export const getUserRoles = (): string[] => {
  const token = getToken()
  if (!token) return []
  const decoded = getDecodedToken(token)
  return decoded?.roles ?? []
}

export const hasRole = (role: string): boolean => {
  return getUserRoles().includes(role)
}

export const isGuest = (): boolean => hasRole('ROLE_GUEST')
export const isUser = (): boolean => hasRole('ROLE_USER')
export const isAdmin = (): boolean => hasRole('ROLE_ADMIN')
