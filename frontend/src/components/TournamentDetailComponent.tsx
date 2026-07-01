import type { Tournament } from "../types/Tournament"

interface Props {
  selectedName: string | null
  tournaments: Tournament[]
}

export default function TournamentDetail({ selectedName, tournaments }: Props) {

  if (!selectedName) {
    return <p style={{ color: 'gray' }}>Klikni na turnir za prikaz detalja.</p>
  }

  const tournament = tournaments.find(t => t.name === selectedName)

  if (!tournament) {
    return <p style={{ color: 'red' }}>Turnir nije pronađen.</p>
  }

  return (
    <div style={{ border: '1px solid #ccc', padding: '1rem', marginTop: '1rem' }}>
      <h3>Detalji: {tournament.name}</h3>
      <p><strong>Igra:</strong> {tournament.game}</p>
      <p><strong>Datum početka:</strong> {tournament.startDate}</p>
      <p><strong>Datum završetka:</strong> {tournament.endDate}</p>
      <p><strong>Max timova:</strong> {tournament.maxTeams}</p>
      <p><strong>Trenutno timova:</strong> {tournament.currentTeams}</p>
      <p><strong>Status:</strong> {tournament.status}</p>
    </div>
  )
}
