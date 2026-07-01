import type { Team } from "../types/Team"

interface Props {
  teams: Team[]
  loading: boolean
  error: string | null
  selectedName: string | null
  onSelect: (name: string) => void
}

export default function TeamList({ teams, loading, error, selectedName, onSelect }: Props) {

  if (loading) {
    return (
      <div style={{ textAlign: 'center', padding: '2rem' }}>
        <p>Učitavanje timova...</p>
      </div>
    )
  }

  if (error) {
    return (
      <div style={{ color: 'red', padding: '1rem' }}>
        <strong>Greška:</strong> {error}
      </div>
    )
  }

  if (teams.length === 0) {
    return <p>Nema dostupnih timova.</p>
  }

  return (
    <div>
      <h2>Timovi</h2>
      <table border={1} cellPadding={8} style={{ borderCollapse: 'collapse', width: '100%' }}>
        <thead>
          <tr>
            <th>Naziv</th>
            <th>Tag</th>
            <th>ELO Rating</th>
          </tr>
        </thead>
        <tbody>
          {teams.map((team) => (
            <tr
              key={team.name}
              onClick={() => onSelect(team.name)}
              style={{
                cursor: 'pointer',
                backgroundColor: selectedName === team.name ? '#d0e8ff' : 'transparent',
              }}
            >
              <td>{team.name}</td>
              <td>{team.tag}</td>
              <td>{team.eloRating}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
