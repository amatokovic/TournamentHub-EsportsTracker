import { Routes, Route } from 'react-router'
import Layout from './components/Layout'
import Home from './pages/Home'
import TournamentListPage from './pages/TournamentListPage'
import TournamentDetail from './pages/TournamentDetail'
import NotFound from './pages/NotFound'
import TeamListPage from './pages/TeamListPage'
import LoginPage from './pages/LoginPage'
import ProtectedRoute from './components/ProtectedRoute'

function App() {
  return (
    <Routes>
      <Route path="/login" element={<LoginPage />} />
      
      <Route element={<Layout />}>
        <Route index element={<Home />} />
        
        <Route path="tournaments">
          <Route index element={<TournamentListPage />} />
          <Route path=":name" element={<TournamentDetail />} />
        </Route>

        <Route element={<ProtectedRoute deniedRoles={['ROLE_GUEST']} />}>
          <Route path="teams" element={<TeamListPage />} />
        </Route>

        <Route path="*" element={<NotFound />} />
      </Route>
    </Routes>
  )
}

export default App
