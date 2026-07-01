import { useEffect, useState } from "react"
import type { Tournament } from "../types/Tournament"
import { mockTournaments } from "../assets/data/mockTournamentData"

const delay = (ms: number) => new Promise(res => setTimeout(res, ms))

interface UseTournamentsResult {
  data: Tournament[]
  loading: boolean
  error: string | null
}

export function useTournaments(): UseTournamentsResult {
    const [data, setData] = useState<Tournament[]>([])
    const [loading, setLoading] = useState<boolean>(true)
    const [error, setError] = useState<string | null>(null)

    useEffect(() => {
        let aktivan = true

    async function dohvatiTurnire() {
      setLoading(true)
      setError(null)
      try {
        await delay(600)
        if (aktivan) {
          setData(mockTournaments)
        }
      } catch (err) {
        if (aktivan) {
          setError('Greška pri dohvatu turnira.')
        }
      } finally {
        if (aktivan) {
          setLoading(false)
        }
      }
    }

    dohvatiTurnire()

    return () => {
      aktivan = false
    }
  }, [])

  return { data, loading, error }
}
