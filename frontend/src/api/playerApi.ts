import api from './axiosConfig'

const API_URL = '/api/players'

export interface PlayerDTO {
  id: number
  teamId: number
  username: string
  role: string
  country: string
}

export interface PlayerCommand {
  username: string
  role: string
  country: string
  teamId: number
}

export const getAllPlayers = async (): Promise<PlayerDTO[]> => {
  const response = await api.get<PlayerDTO[]>(API_URL)
  return response.data
}

export const getPlayersByTeam = async (teamId: number): Promise<PlayerDTO[]> => {
  const response = await api.get<PlayerDTO[]>(`${API_URL}/team/${teamId}`)
  return response.data
}

export const createPlayer = async (p: PlayerCommand): Promise<PlayerDTO> => {
  const response = await api.post<PlayerDTO>(API_URL, p)
  return response.data
}
