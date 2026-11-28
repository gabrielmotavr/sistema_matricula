import { BrowserRouter, Navigate, Route, Routes } from 'react-router-dom'
import RotaProtegida from './components/RotaProtegida'
import { AuthProvider } from './contexts/AuthContext'
import AlunoPage from './pages/AlunoPage'
import Login from './pages/Login'
import ProfessorPage from './pages/ProfessorPage'
import SecretariaPage from './pages/SecretariaPage'

export default function App() {
  return (
    <AuthProvider>
      <BrowserRouter>
        <Routes>
          <Route path="/login" element={<Login />} />
          <Route
            path="/aluno"
            element={
              <RotaProtegida perfil="ALUNO">
                <AlunoPage />
              </RotaProtegida>
            }
          />
          <Route
            path="/professor"
            element={
              <RotaProtegida perfil="PROFESSOR">
                <ProfessorPage />
              </RotaProtegida>
            }
          />
          <Route
            path="/secretaria"
            element={
              <RotaProtegida perfil="SECRETARIA">
                <SecretariaPage />
              </RotaProtegida>
            }
          />
          <Route path="*" element={<Navigate to="/login" replace />} />
        </Routes>
      </BrowserRouter>
    </AuthProvider>
  )
}
