import { useState, useEffect } from 'react'
import { useParams, Link, useSearchParams, useNavigate } from 'react-router'
import { getTournament, updateTournament, type TournamentDTO, type TournamentCommand } from '../api/tournamentApi'
import { getPlayersByTeam, type PlayerDTO } from '../api/playerApi'
import axios from 'axios'
import { useAuth } from '../context/AuthContext'

export default function TournamentDetail() {
  const { name } = useParams<{ name: string }>()
  const [searchParams] = useSearchParams()
  const [tournament, setTournament] = useState<TournamentDTO | null>(null)
  const [players, setPlayers] = useState<PlayerDTO[]>([])
  const [editMode, setEditMode] = useState(searchParams.get('edit') === 'true')
  const [form, setForm] = useState<TournamentCommand>({
    name: '', game: '', startDate: '', maxTeams: 8, prizePool: 0,
  })
  const [saving, setSaving] = useState(false)
  const navigate = useNavigate()
  const { isAdmin } = useAuth()

  useEffect(() => {
    if (name) {
      getTournament(decodeURIComponent(name)).then(async data => {
        setTournament(data)
        setForm({
          name: data.name,
          game: data.game,
          startDate: data.startDate,
          maxTeams: data.maxTeams,
          prizePool: 0,
        })

        try {
          const teamsRes = await axios.get(`http://localhost:8080/api/teams/tournament/${data.id}`)
          const teamIds: number[] = teamsRes.data.map((t: any) => t.id)
          const playerPromises = teamIds.map((tid: number) =>
            axios.get(`http://localhost:8080/api/players/team/${tid}`)
          )
          const playerResults = await Promise.all(playerPromises)
          const allPlayers = playerResults.flatMap(r => r.data)
          setPlayers(allPlayers)
        } catch {
        }
      })
    }
  }, [name])

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const { name, value } = e.target
    setForm(prev => ({
      ...prev,
      [name]: name === 'maxTeams' || name === 'prizePool' ? Number(value) : value,
    }))
  }

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    if (!name) return
    setSaving(true)
    try {
      const updated = await updateTournament(decodeURIComponent(name), form)
      setTournament(updated)
      setEditMode(false)
      if (updated.name !== decodeURIComponent(name!)) {
        navigate(`/tournaments/${encodeURIComponent(updated.name)}`, { replace: true })
      }
    } catch {
      alert('Greška pri ažuriranju!')
    } finally {
      setSaving(false)
    }
  }

  if (!tournament) return <p className="loading">Učitavanje...</p>

  return (
    <div className="detail-card">
      <h2>{tournament.name}</h2>

      {!editMode ? (
        <>
          <div className="detail-grid">
            <div className="detail-item">
              <span className="label">Igra</span>
              <span className="value">{tournament.game}</span>
            </div>
            <div className="detail-item">
              <span className="label">Datum početka</span>
              <span className="value">{tournament.startDate}</span>
            </div>
            <div className="detail-item">
              <span className="label">Datum završetka</span>
              <span className="value">{tournament.endDate ?? '-'}</span>
            </div>
            <div className="detail-item">
              <span className="label">Max timova</span>
              <span className="value">{tournament.maxTeams}</span>
            </div>
            <div className="detail-item">
              <span className="label">Trenutno timova</span>
              <span className="value">{tournament.currentTeams}</span>
            </div>
            <div className="detail-item">
              <span className="label">Status</span>
              <span className="value">{tournament.status}</span>
            </div>
          </div>

          {players.length > 0 && (
            <div style={{ marginTop: '2rem' }}>
              <h3 style={{ color: '#38bdf8', marginBottom: '1rem' }}>Igrači</h3>
              <table className="data-table">
                <thead>
                  <tr>
                    <th>Username</th>
                    <th>Uloga</th>
                    <th>Država</th>
                  </tr>
                </thead>
                <tbody>
                  {players.map(p => (
                    <tr key={p.id}>
                      <td>{p.username}</td>
                      <td>{p.role}</td>
                      <td>{p.country}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}

          <div className="detail-actions" style={{ marginTop: '1.5rem' }}>
            {isAdmin() && (
              <button onClick={() => setEditMode(true)} className="btn btn-primary">Uredi</button>
            )}
          <Link to="/tournaments" className="btn">Natrag</Link>
          </div>
        </>
      ) : (
        <form onSubmit={handleSubmit} className="student-form" style={{ marginTop: '1rem' }}>
          <div className="form-group">
            <label>Naziv</label>
            <input name="name" value={form.name} onChange={handleChange} required />
          </div>
          <div className="form-group">
            <label>Igra</label>
            <input name="game" value={form.game} onChange={handleChange} required />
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
              {saving ? 'Spremam...' : 'Spremi'}
            </button>
            <button type="button" className="btn" onClick={() => setEditMode(false)}>
              Odustani
            </button>
          </div>
        </form>
      )}
    </div>
  )
}
