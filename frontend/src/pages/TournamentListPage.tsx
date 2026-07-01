import { useState, useEffect } from 'react'
import { useNavigate } from 'react-router'
import { getAllTournaments, createTournament, deleteTournament, type TournamentDTO, type TournamentCommand } from '../api/tournamentApi'
import { useAuth } from '../context/AuthContext'

export default function TournamentListPage() {
  const [tournaments, setTournaments] = useState<TournamentDTO[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState<string | null>(null)
  const navigate = useNavigate()
  const { isAdmin } = useAuth()


  const [form, setForm] = useState<TournamentCommand>({
    name: '', game: '', startDate: '', maxTeams: 8, prizePool: 0,
  })
  const [saving, setSaving] = useState(false)

  useEffect(() => {
    getAllTournaments()
      .then(setTournaments)
      .catch(() => setError('Greška pri dohvaćanju. Je li backend pokrenut?'))
      .finally(() => setLoading(false))
  }, [])

  useEffect(() => {
  const token = localStorage.getItem('accessToken')
  if (token) {
    const payload = JSON.parse(atob(token.split('.')[1]))
    console.log('JWT payload:', payload)
  }
}, [])

  const handleDelete = async (name: string) => {
    if (!confirm(`Obrisati turnir "${name}"?`)) return
    setTournaments(prev => prev.filter(t => t.name !== name))
    try {
      await deleteTournament(name)
    } catch {
      alert('Greška pri brisanju!')
      const data = await getAllTournaments()
      setTournaments(data)
    }
  }

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const { name, value } = e.target
    setForm(prev => ({
      ...prev,
      [name]: name === 'maxTeams' || name === 'prizePool' ? Number(value) : value,
    }))
  }

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    setSaving(true)
    try {
      await createTournament(form)
      setForm({ name: '', game: '', startDate: '', maxTeams: 8, prizePool: 0 })
      const data = await getAllTournaments()
      setTournaments(data)
    } catch {
      alert('Greška! Turnir s tim imenom možda već postoji.')
    } finally {
      setSaving(false)
    }
  }

  if (loading) return <p className="loading">Učitavanje...</p>
  if (error) return <p className="error">{error}</p>

  return (
    <div>
      <div className="page-header">
        <h2>Popis turnira</h2>
      </div>

      <table className="data-table">
        <thead>
          <tr>
            <th>Naziv</th>
            <th>Igra</th>
            <th>Datum početka</th>
            <th style={{ width: '160px' }}>Akcije</th>
          </tr>
        </thead>
        <tbody>
          {tournaments.map(t => (
            <tr key={t.name}>
              <td onClick={() => navigate(`/tournaments/${encodeURIComponent(t.name)}`)} style={{ cursor: 'pointer' }}>{t.name}</td>
              <td onClick={() => navigate(`/tournaments/${encodeURIComponent(t.name)}`)} style={{ cursor: 'pointer' }}>{t.game}</td>
              <td onClick={() => navigate(`/tournaments/${encodeURIComponent(t.name)}`)} style={{ cursor: 'pointer' }}>{t.startDate}</td>
              <td className="actions" style={{ width: '160px', minHeight: '44px' }}>
                {isAdmin() && (
                  <button onClick={() => navigate(`/tournaments/${encodeURIComponent(t.name)}?edit=true`)} className="btn btn-sm btn-edit">
                    Uredi
                  </button>
                )}
                {isAdmin() && (
                  <button onClick={() => handleDelete(t.name)} className="btn btn-sm btn-delete">
                    Obriši
                  </button>
                )}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
      {tournaments.length === 0 && <p className="empty">Nema turnira.</p>}

      {/* Forma za novi turnir — samo admin */}
      {isAdmin() && (
        <div className="form-container" style={{ marginTop: '2rem' }}>
          <h2>Novi turnir</h2>
          <form onSubmit={handleSubmit} className="student-form">
            <div className="form-group">
              <label>Naziv turnira</label>
              <input name="name" value={form.name} onChange={handleChange} placeholder="npr. EU Masters 2025" required />
            </div>
            <div className="form-group">
              <label>Igra</label>
              <input name="game" value={form.game} onChange={handleChange} placeholder="npr. League of Legends" required />
            </div>
            <div className="form-group">
              <label>Datum početka</label>
              <input name="startDate" type="date" value={form.startDate} onChange={handleChange} required />
            </div>
            <div className="form-group">
              <label>Max timova</label>
              <input name="maxTeams" type="number" value={form.maxTeams} onChange={handleChange} min={2} max={64} required />
            </div>
            <div className="form-actions">
              <button type="submit" className="btn btn-primary" disabled={saving}>
                {saving ? 'Spremam...' : 'Dodaj turnir'}
              </button>
            </div>
          </form>
        </div>
      )}
    </div>
  )
}
