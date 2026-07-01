import { useState } from 'react'
import { useNavigate } from 'react-router'
import { login } from '../services/authService.ts'
import { useAuth } from '../context/AuthContext'

export default function LoginPage() {
  const [form, setForm] = useState({ username: '', password: '' })
  const [error, setError] = useState<string | null>(null)
  const [loading, setLoading] = useState(false)
  const navigate = useNavigate()
  const { login: contextLogin } = useAuth()

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    setForm(prev => ({ ...prev, [e.target.name]: e.target.value }))
  }

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    setLoading(true)
    setError(null)
    try {
        const token = await login(form.username, form.password)
        contextLogin(token)
        navigate('/')
    } catch {
      setError('Neispravno korisničko ime ili lozinka.')
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="main-content" style={{ maxWidth: '400px', marginTop: '4rem' }}>
      <div className="detail-card">
        <h2>Prijava</h2>
        {error && (
          <p className="error" style={{ marginBottom: '1rem' }}>{error}</p>
        )}
        <form onSubmit={handleSubmit} className="student-form">
          <div className="form-group">
            <label>Korisničko ime</label>
            <input
              name="username"
              value={form.username}
              onChange={handleChange}
              placeholder="admin ili user"
              required
            />
          </div>
          <div className="form-group">
            <label>Lozinka</label>
            <input
              name="password"
              type="password"
              value={form.password}
              onChange={handleChange}
              placeholder="password"
              required
            />
          </div>
          <div className="form-actions">
            <button
              type="submit"
              className="btn btn-primary"
              disabled={loading}
            >
              {loading ? 'Prijava...' : 'Prijava'}
            </button>
          </div>
        </form>

        <div style={{ marginTop: '1rem', color: '#94a3b8', fontSize: '0.85rem' }}>
          <p>Demo korisnici:</p>
          <p><strong>admin</strong> / password - puni pristup</p>
          <p><strong>user</strong> / password - čitanje + timovi</p>
          <p><strong>guest</strong> / guest - samo turniri</p>
        </div>
      </div>
    </div>
  )
}
