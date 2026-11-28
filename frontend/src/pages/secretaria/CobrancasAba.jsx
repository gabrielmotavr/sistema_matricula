import { useEffect, useState } from 'react'
import Mensagem from '../../components/Mensagem'
import { api } from '../../services/api'
import { formatarDataHora, formatarMoeda } from '../../utils/formatos'

// Cobranças recebidas pelo sistema de cobranças (RN07)
export default function CobrancasAba() {
  const [semestres, setSemestres] = useState([])
  const [semestre, setSemestre] = useState('')
  const [cobrancas, setCobrancas] = useState([])
  const [mensagem, setMensagem] = useState(null)

  useEffect(() => {
    api('/secretaria/periodos')
      .then((periodos) => {
        const lista = periodos.map((p) => p.semestre)
        setSemestres(lista)
        setSemestre(lista[0] ?? '')
      })
      .catch((e) => setMensagem({ tipo: 'erro', texto: e.message }))
  }, [])

  useEffect(() => {
    if (!semestre) return
    api(`/secretaria/cobrancas?semestre=${encodeURIComponent(semestre)}`)
      .then(setCobrancas)
      .catch((e) => setMensagem({ tipo: 'erro', texto: e.message }))
  }, [semestre])

  const total = cobrancas.reduce((soma, c) => soma + Number(c.valorTotal), 0)

  return (
    <section>
      <Mensagem mensagem={mensagem} onFechar={() => setMensagem(null)} />
      <div className="cartao">
        <div className="titulo-com-filtro">
          <h2>Notificações enviadas ao sistema de cobranças</h2>
          <select value={semestre} onChange={(e) => setSemestre(e.target.value)} aria-label="Semestre">
            {semestres.map((s) => (
              <option key={s} value={s}>
                {s}
              </option>
            ))}
          </select>
        </div>
        <p className="aviso">
          A cada matrícula ou cancelamento, o sistema de matrículas notifica o sistema de cobranças com as disciplinas e o
          valor do semestre de cada aluno.
        </p>
        {cobrancas.length === 0 ? (
          <p className="aviso">Nenhuma cobrança neste semestre.</p>
        ) : (
          <div className="tabela-rolagem">
            <table>
              <thead>
                <tr>
                  <th>Aluno</th>
                  <th>Disciplinas</th>
                  <th>Valor total</th>
                  <th>Última notificação</th>
                </tr>
              </thead>
              <tbody>
                {cobrancas.map((c) => (
                  <tr key={c.id}>
                    <td>{c.alunoNome}</td>
                    <td>{c.disciplinas.length ? c.disciplinas.join(', ') : '-'}</td>
                    <td>{formatarMoeda(c.valorTotal)}</td>
                    <td>{formatarDataHora(c.dataNotificacao)}</td>
                  </tr>
                ))}
              </tbody>
              <tfoot>
                <tr>
                  <td colSpan={2}>
                    <strong>Total</strong>
                  </td>
                  <td>
                    <strong>{formatarMoeda(total)}</strong>
                  </td>
                  <td />
                </tr>
              </tfoot>
            </table>
          </div>
        )}
      </div>
    </section>
  )
}
