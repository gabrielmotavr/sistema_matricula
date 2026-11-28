// Cliente HTTP da aplicação: envia o token JWT em todas as requisições
// e transforma as respostas de erro da API ({ "erro": "..." }) em exceções.

const API_URL = import.meta.env.VITE_API_URL ?? ''
const CHAVE_TOKEN = 'sm_token'

export function obterToken() {
  return localStorage.getItem(CHAVE_TOKEN)
}

export function salvarToken(token) {
  localStorage.setItem(CHAVE_TOKEN, token)
}

export function removerToken() {
  localStorage.removeItem(CHAVE_TOKEN)
}

// Chamado quando a API responde 401 (token ausente, inválido ou expirado)
let aoExpirarSessao = () => {}
export function definirAoExpirarSessao(callback) {
  aoExpirarSessao = callback
}

export async function api(caminho, { method = 'GET', body } = {}) {
  const headers = { 'Content-Type': 'application/json' }
  const token = obterToken()
  if (token) {
    headers.Authorization = `Bearer ${token}`
  }

  const resposta = await fetch(`${API_URL}/api${caminho}`, {
    method,
    headers,
    body: body !== undefined ? JSON.stringify(body) : undefined,
  })

  if (resposta.status === 401 && token) {
    aoExpirarSessao()
  }

  const texto = await resposta.text()
  const dados = texto ? JSON.parse(texto) : null

  if (!resposta.ok) {
    const mensagem = dados?.erro ?? `Erro ${resposta.status}`
    throw new Error(mensagem)
  }
  return dados
}
