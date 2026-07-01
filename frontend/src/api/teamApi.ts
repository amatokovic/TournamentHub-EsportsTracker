import api from './axiosConfig'

const API_URL = '/api/teams'

export interface TeamDTO {
  id: number
  tournamentId: number
  name: string
  tag: string
  eloRating: number
  wins: number
  losses: number
}

export interface TeamCommand {
  name: string
  tag: string
  eloRating: number
  tournamentId: number
}

export const getAllTeams = async (): Promise<TeamDTO[]> => {
  const response = await api.get<TeamDTO[]>(API_URL)
  return response.data
}

export const getTeamById = async (id: number): Promise<TeamDTO> => {
  const response = await api.get<TeamDTO>(`${API_URL}/${id}`)
  return response.data
}

export const createTeam = async (t: TeamCommand): Promise<TeamDTO> => {
  const response = await api.post<TeamDTO>(API_URL, t)
  return response.data
}

export const updateTeam = async (id: number, t: TeamCommand): Promise<TeamDTO> => {
  const response = await api.put<TeamDTO>(`${API_URL}/${id}`, t)
  return response.data
}

export const deleteTeam = async (id: number): Promise<void> => {
  await api.delete(`${API_URL}/${id}`)
}
