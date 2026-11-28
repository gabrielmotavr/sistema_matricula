import { useState } from 'react'
import { Navigate, useNavigate } from 'react-router-dom'
import { PAGINA_DO_PERFIL, useAuth } from '../contexts/auth'

// UC01 - Realizar Login
export default function Login() {
  const { usuario, login } = useAuth()
  const navigate = useNavigate()
  const [form, setForm] = useState({ login: '', senha: '' })
  const [erro, setErro] = useState('')
  const [enviando, setEnviando] = useState(false)

  if (usuario) {
    return <Navigate to={PAGINA_DO_PERFIL[usuario.perfil]} replace />
  }

  function alterar(e) {
    setForm({ ...form, [e.target.name]: e.target.value })
  }

  async function entrar(e) {
    e.preventDefault()
    setErro('')
    setEnviando(true)
    try {
      const logado = await login(form.login.trim(), form.senha)
      navigate(PAGINA_DO_PERFIL[logado.perfil], { replace: true })
    } catch (err) {
      setErro(err.message)
    } finally {
      setEnviando(false)
    }
  }

  return (
    <div className="tela-login">
      <form className="cartao-login" onSubmit={entrar}>
        <div className="marca-login">🎓</div>
        <h1>Sistema de Matrículas</h1>
        <p className="subtitulo">Entre com seu usuário e senha</p>

        <label>
          Usuário
          <input name="login" value={form.login} onChange={alterar} autoComplete="username" autoFocus required />
        </label>
        <label>
          Senha
          <input
            name="senha"
            type="password"
            value={form.senha}
            onChange={alterar}
            autoComplete="current-password"
            required
          />
        </label>

        {erro && <p className="erro">{erro}</p>}

        <button className="botao" type="submit" disabled={enviando}>
          {enviando ? 'Entrando...' : 'Entrar'}
        </button>
      </form>
    </div>
  )
}
