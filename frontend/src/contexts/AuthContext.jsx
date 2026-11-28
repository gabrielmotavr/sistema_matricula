import { useCallback, useEffect, useState } from 'react'
import { api, definirAoExpirarSessao, obterToken, removerToken, salvarToken } from '../services/api'
import { AuthContext } from './auth'

// Guarda o usuário logado e oferece login() e logout() para toda a aplicação.
export function AuthProvider({ children }) {
  const [usuario, setUsuario] = useState(null)
  const [carregando, setCarregando] = useState(true)

  const logout = useCallback(() => {
    removerToken()
    setUsuario(null)
  }, [])

  // Ao abrir a página, se já existe um token salvo, confirma com a API quem é o usuário.
  useEffect(() => {
    definirAoExpirarSessao(logout)
    if (!obterToken()) {
      setCarregando(false)
      return
    }
    api('/auth/me')
      .then(setUsuario)
      .catch(logout)
      .finally(() => setCarregando(false))
  }, [logout])

  async function login(login, senha) {
    const resposta = await api('/auth/login', { method: 'POST', body: { login, senha } })
    salvarToken(resposta.token)
    setUsuario(resposta.usuario)
    return resposta.usuario
  }

  return (
    <AuthContext.Provider value={{ usuario, carregando, login, logout }}>
      {children}
    </AuthContext.Provider>
  )
}

