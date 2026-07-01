import { useState, useEffect } from 'react'
import {
  getAllTeams,
  createTeam,
  deleteTeam,
  updateTeam,
  type TeamDTO,
  type TeamCommand
} from '../api/teamApi'
import { useAuth } from '../context/AuthContext'

export default function TeamListPage() {
  const [teams, setTeams] = useState<TeamDTO[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState<string | null>(null)
  const [saving, setSaving] = useState(false)
  const [editTeam, setEditTeam] = useState<TeamDTO | null>(null)

  const emptyForm: TeamCommand = {
    name: '',
    tag: '',
    eloRating: 1000,
    tournamentId: 1
  }

  const [form, setForm] = useState<TeamCommand>(emptyForm)
  
  const { isAdmin } = useAuth()

  useEffect(() => {
    getAllTeams()
      .then(setTeams)
      .catch(() => setError('Greška pri dohvaćanju. Je li backend pokrenut?'))
      .finally(() => setLoading(false))
  }, [])

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const { name, value } = e.target

    setForm(prev => ({
      ...prev,
      [name]: name === 'eloRating' || name === 'tournamentId'
        ? Number(value)
        : value,
    }))
  }

  const handleDelete = async (id: number, name: string) => {
    if (!confirm(`Obrisati tim "${name}"?`)) return

    setTeams(prev => prev.filter(t => t.id !== id))

    try {
      await deleteTeam(id)
    } catch {
      alert('Greška pri brisanju!')
      const data = await getAllTeams()
      setTeams(data)
    }
  }

  const handleEdit = (team: TeamDTO) => {
    setEditTeam(team)
    setForm({
      name: team.name,
      tag: team.tag,
      eloRating: team.eloRating,
      tournamentId: team.tournamentId,
    })
  }

  const handleCancel = () => {
    setEditTeam(null)
    setForm(emptyForm)
  }

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    setSaving(true)

    try {
      if (editTeam) {
        await updateTeam(editTeam.id, form)
        setEditTeam(null)
      } else {
        await createTeam(form)
      }

      setForm(emptyForm)
      const data = await getAllTeams()
      setTeams(data)
    } catch {
      alert(editTeam ? 'Greška pri ažuriranju!' : 'Greška pri kreiranju!')
    } finally {
      setSaving(false)
    }
  }

  if (loading) return <p className="loading">Učitavanje...</p>
  if (error) return <p className="error">{error}</p>

  return (
    <div>
      <div className="page-header">
        <h2>Timovi</h2>
      </div>

      <table className="data-table">
        <thead>
          <tr>
            <th>Naziv</th>
            <th>Tag</th>
            <th>ELO</th>
            <th>Pobjede</th>
            <th>Porazi</th>
            <th>Turnir ID</th>
            <th>Akcije</th>
          </tr>
        </thead>

        <tbody>
          {teams.map(team => (
            <tr key={team.id}>
              <td>{team.name}</td>
              <td>{team.tag}</td>
              <td>{team.eloRating}</td>
              <td>{team.wins}</td>
              <td>{team.losses}</td>
              <td>{team.tournamentId}</td>
              <td>
                <div className="actions">
                  {isAdmin() && (
                    <button className="btn btn-sm btn-edit" onClick={() => handleEdit(team)}>Uredi</button>
                  )}
                  {isAdmin() && (
                    <button className="btn btn-sm btn-delete" onClick={() => handleDelete(team.id, team.name)}>Obriši</button>
                  )}
                </div>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {teams.length === 0 && <p className="empty">Nema timova.</p>}

      <div className="form-container" style={{ marginTop: '32px' }}>
        <h2>{editTeam ? `Uredi tim: ${editTeam.name}` : 'Novi tim'}</h2>

        <form onSubmit={handleSubmit} className="student-form">
          <div className="form-group">
            <label>Naziv</label>
            <input
              name="name"
              value={form.name}
              onChange={handleChange}
              required
            />
          </div>

          <div className="form-group">
            <label>Tag</label>
            <input
              name="tag"
              value={form.tag}
              onChange={handleChange}
              required
            />
          </div>

          <div className="form-group">
            <label>ELO Rating</label>
            <input
              name="eloRating"
              type="number"
              value={form.eloRating}
              onChange={handleChange}
              min={0}
              required
            />
          </div>

          <div className="form-group">
            <label>Tournament ID</label>
            <input
              name="tournamentId"
              type="number"
              value={form.tournamentId}
              onChange={handleChange}
              min={1}
              required
            />
          </div>

          <div className="form-actions">
            <button type="submit" className="btn btn-primary" disabled={saving}>
              {saving
                ? 'Spremam...'
                : editTeam
                  ? 'Spremi izmjene'
                  : 'Dodaj tim'}
            </button>

            {editTeam && (
              <button type="button" className="btn" onClick={handleCancel}>
                Odustani
              </button>
            )}
          </div>
        </form>
      </div>
    </div>
  )
}
