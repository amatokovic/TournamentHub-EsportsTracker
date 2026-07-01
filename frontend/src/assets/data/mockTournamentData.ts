import type { Tournament } from "../../types/Tournament";

export const mockTournaments: Tournament[] = [
      {
    name: 'EU Masters Spring 2025',
    game: 'League of Legends',
    startDate: '2025-03-10',
    endDate: '2025-04-20',
    maxTeams: 16,
    currentTeams: 16,
    status: 'ONGOING',
  },
  {
    name: 'Valorant Champions Tour 2025',
    game: 'Valorant',
    startDate: '2025-06-01',
    endDate: '2025-07-15',
    maxTeams: 32,
    currentTeams: 18,
    status: 'UPCOMING',
  },
  {
    name: 'CS2 Major Prague',
    game: 'Counter-Strike 2',
    startDate: '2025-01-05',
    endDate: '2025-01-25',
    maxTeams: 24,
    currentTeams: 24,
    status: 'FINISHED',
  },
]
