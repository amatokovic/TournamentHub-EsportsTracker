import { Link } from 'react-router'

export default function NotFound() {
  return (
    <div className="not-found">
      <h1>404</h1>
      <p>Stranica nije pronađena</p>
      <Link to="/" className="btn btn-primary">Početna</Link>
    </div>
  )
}
