import Layout from '../components/Layout'
import { useAuth } from '../contexts/auth'

export default function SecretariaPage() {
  const { usuario } = useAuth()
  return (
    <Layout titulo="Área da Secretaria">
      <div className="cartao">
        <p>Olá, {usuario.nome}! Você está autenticado como secretaria.</p>
        <p className="aviso">Os cadastros e o controle do período de matrículas serão implementados na etapa do protótipo.</p>
      </div>
    </Layout>
  )
}
