import Layout from '../components/Layout'
import { useAuth } from '../contexts/auth'

export default function ProfessorPage() {
  const { usuario } = useAuth()
  return (
    <Layout titulo="Área do Professor">
      <div className="cartao">
        <p>Olá, {usuario.nome}! Você está autenticado como professor.</p>
        <p className="aviso">A consulta de alunos por disciplina será implementada na etapa do protótipo.</p>
      </div>
    </Layout>
  )
}
