import { Link } from 'react-router'

export default function Home() {
  return (
    <div className="home">
      <h1>TourneyHub - Esports Tracker</h1>
      <p>Organizacija i praćenje esports turnira, timova, mečeva i ELO ljestvica.</p>
      <Link to="/tournaments" className="btn btn-primary">
        Pregledaj turnire
      </Link>
    </div>
  )
}
