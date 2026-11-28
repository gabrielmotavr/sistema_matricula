import Layout from '../components/Layout'
import { useAuth } from '../contexts/auth'

export default function AlunoPage() {
  const { usuario } = useAuth()
  return (
    <Layout titulo="Área do Aluno">
      <div className="cartao">
        <p>Olá, {usuario.nome}! Você está autenticado como aluno.</p>
        <p className="aviso">As telas de matrícula serão implementadas na etapa do protótipo.</p>
      </div>
    </Layout>
  )
}
