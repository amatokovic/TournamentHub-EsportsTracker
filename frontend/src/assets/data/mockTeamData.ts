import type { Team } from "../../types/Team";

export const mockTeams: Team[] = [
  {
    tournamentId: 1,
    name: 'Team Vitality',
    tag: 'VIT',
    eloRating: 1450,
    wins: 8,
    losses: 2,
  },
  {
    tournamentId: 1,
    name: 'Fnatic',
    tag: 'FNC',
    eloRating: 1380,
    wins: 6,
    losses: 4,
  },
  {
    tournamentId: 2,
    name: 'Cloud9',
    tag: 'C9',
    eloRating: 1520,
    wins: 10,
    losses: 1,
  },
]
