import type { Tournament } from "../types/Tournament"

interface Props {
  tournaments: Tournament[]
  loading: boolean
  error: string | null
  selectedName: string | null
  onSelect: (name: string) => void
}

export default function TournamentList({ tournaments, loading, error, selectedName, onSelect }: Props) {

  if (loading) {
    return (
      <div style={{ textAlign: 'center', padding: '2rem' }}>
        <p>Učitavanje turnira...</p>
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

  if (tournaments.length === 0) {
    return <p>Nema dostupnih turnira.</p>
  }

  return (
    <div>
      <h2>Turniri</h2>
      <table border={1} cellPadding={8} style={{ borderCollapse: 'collapse', width: '100%' }}>
        <thead>
          <tr>
            <th>Naziv</th>
            <th>Igra</th>
            <th>Datum početka</th>
          </tr>
        </thead>
        <tbody>
          {tournaments.map((tournament) => (
            <tr
              key={tournament.name}
              onClick={() => onSelect(tournament.name)}
              style={{
                cursor: 'pointer',
                backgroundColor: selectedName === tournament.name ? '#d0e8ff' : 'transparent',
              }}
            >
              <td>{tournament.name}</td>
              <td>{tournament.game}</td>
              <td>{tournament.startDate}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
