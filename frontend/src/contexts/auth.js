import { createContext, useContext } from 'react'

export const AuthContext = createContext(null)

// Acesso ao usuário logado e às funções login() e logout()
export function useAuth() {
  return useContext(AuthContext)
}

// Página inicial de cada perfil
export const PAGINA_DO_PERFIL = {
  ALUNO: '/aluno',
  PROFESSOR: '/professor',
  SECRETARIA: '/secretaria',
}
