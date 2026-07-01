import api from './axiosConfig'

const API_URL = '/api/tournaments'

export interface TournamentDTO {
  id : number
  name: string
  game: string
  startDate: string
  endDate: string
  maxTeams: number
  currentTeams: number
  status: string
}

export interface TournamentCommand {
  name: string
  game: string
  startDate: string
  maxTeams: number
  prizePool: number
}

export const getAllTournaments = async (): Promise<TournamentDTO[]> => {
  const response = await api.get<TournamentDTO[]>(API_URL)
  return response.data
}

export const getTournament = async (name: string): Promise<TournamentDTO> => {
  const response = await api.get<TournamentDTO>(`${API_URL}/name/${name}`)
  return response.data
}

export const createTournament = async (t: TournamentCommand): Promise<TournamentDTO> => {
  const response = await api.post<TournamentDTO>(API_URL, t)
  return response.data
}

export const deleteTournament = async (name: string): Promise<void> => {
  await api.delete(`${API_URL}/${name}`)
}

export const updateTournament = async (name: string, t: TournamentCommand): Promise<TournamentDTO> => {
  const response = await api.put<TournamentDTO>(
    `${API_URL}/${encodeURIComponent(name)}`,
    t
  )
  return response.data
}
