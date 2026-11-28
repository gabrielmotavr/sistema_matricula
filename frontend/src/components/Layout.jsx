import { useAuth } from '../contexts/auth'

const NOME_PERFIL = {
  ALUNO: 'Aluno',
  PROFESSOR: 'Professor',
  SECRETARIA: 'Secretaria',
}

// Estrutura comum das páginas internas: cabeçalho com o usuário logado e botão Sair.
export default function Layout({ titulo, children }) {
  const { usuario, logout } = useAuth()

  return (
    <div className="layout">
      <header className="topo">
        <div className="marca">
          <span className="marca-icone">🎓</span>
          <span>Sistema de Matrículas</span>
        </div>
        <div className="usuario">
          <span>
            {usuario.nome} <small className="perfil">{NOME_PERFIL[usuario.perfil]}</small>
          </span>
          <button className="botao secundario" onClick={logout}>
            Sair
          </button>
        </div>
      </header>
      <main className="conteudo">
        <h1>{titulo}</h1>
        {children}
      </main>
    </div>
  )
}
