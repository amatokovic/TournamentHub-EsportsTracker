import { useEffect, useState } from "react"
import type { Team } from "../types/Team"
import { mockTeams } from "../assets/data/mockTeamData"

const delay = (ms: number) => new Promise(res => setTimeout(res, ms))

interface UseTeamsResult {
  data: Team[]
  loading: boolean
  error: string | null
}

export function useTeams(): UseTeamsResult {
  const [data, setData] = useState<Team[]>([])
  const [loading, setLoading] = useState<boolean>(true)
  const [error, setError] = useState<string | null>(null)

  useEffect(() => {
    let aktivan = true

    async function dohvatiTimove() {
      setLoading(true)
      setError(null)
      try {
        await delay(600)
        if (aktivan) {
          setData(mockTeams)
        }
      } catch (err) {
        if (aktivan) {
          setError('Greška pri dohvatu timova.')
        }
      } finally {
        if (aktivan) {
          setLoading(false)
        }
      }
    }

    dohvatiTimove()

    return () => {
      aktivan = false
    }
  }, [])

  return { data, loading, error }
}
