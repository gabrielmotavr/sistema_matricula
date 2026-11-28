import { Navigate } from 'react-router-dom'
import { PAGINA_DO_PERFIL, useAuth } from '../contexts/auth'

// Só mostra a página se houver usuário logado com o perfil permitido.
// Sem login -> vai para /login. Perfil errado -> vai para a página do próprio perfil.
export default function RotaProtegida({ perfil, children }) {
  const { usuario, carregando } = useAuth()

  if (carregando) {
    return <p className="carregando">Carregando...</p>
  }
  if (!usuario) {
    return <Navigate to="/login" replace />
  }
  if (perfil && usuario.perfil !== perfil) {
    return <Navigate to={PAGINA_DO_PERFIL[usuario.perfil]} replace />
  }
  return children
}
