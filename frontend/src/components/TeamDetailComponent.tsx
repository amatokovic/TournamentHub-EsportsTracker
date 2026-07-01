import type { Team } from "../types/Team"

interface Props {
  selectedName: string | null
  teams: Team[]
}

export default function TeamDetail({ selectedName, teams }: Props) {

  if (!selectedName) {
    return <p style={{ color: 'gray' }}>Klikni na tim za prikaz detalja.</p>
  }

  const team = teams.find(t => t.name === selectedName)

  if (!team) {
    return <p style={{ color: 'red' }}>Tim nije pronađen.</p>
  }

  return (
    <div style={{ border: '1px solid #ccc', padding: '1rem', marginTop: '1rem' }}>
      <h3>Detalji: {team.name}</h3>
      <p><strong>Tag:</strong> {team.tag}</p>
      <p><strong>ELO Rating:</strong> {team.eloRating}</p>
      <p><strong>Pobjede:</strong> {team.wins}</p>
      <p><strong>Porazi:</strong> {team.losses}</p>
      <p><strong>Tournament ID:</strong> {team.tournamentId}</p>
    </div>
  )
}
