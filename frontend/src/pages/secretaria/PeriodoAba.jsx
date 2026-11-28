import { useCallback, useEffect, useState } from 'react'
import Etiqueta from '../../components/Etiqueta'
import Mensagem from '../../components/Mensagem'
import { api } from '../../services/api'
import { LIMITES, STATUS_DISCIPLINA, formatarData } from '../../utils/formatos'

const COR_STATUS = { EM_MATRICULA: 'azul', ATIVA: 'verde', CANCELADA: 'vermelha' }

// UC13 (abrir período), UC14 (encerrar período) e UC15 (ativar/cancelar disciplinas)
export default function PeriodoAba() {
  const [periodos, setPeriodos] = useState([])
  const [atual, setAtual] = useState(null)
  const [acompanhamento, setAcompanhamento] = useState([])
  const [form, setForm] = useState({ semestre: '', dataInicio: '', dataFim: '' })
  const [mensagem, setMensagem] = useState(null)

  // Busca os períodos, o período atual e o acompanhamento das disciplinas do semestre atual
  const carregar = useCallback(
    () =>
      Promise.all([api('/secretaria/periodos'), api('/secretaria/periodos/atual')])
        .then(async ([lista, periodoAtual]) => {
          const semestre = periodoAtual?.periodo?.semestre
          const disciplinas = semestre
            ? await api(`/secretaria/acompanhamento?semestre=${encodeURIComponent(semestre)}`)
            : []
          setPeriodos(lista)
          setAtual(periodoAtual)
          setAcompanhamento(disciplinas)
        })
        .catch((e) => setMensagem({ tipo: 'erro', texto: e.message })),
    [],
  )

  useEffect(() => {
    carregar()
  }, [carregar])

  const emAndamento = atual?.periodo && !atual.periodo.encerrado

  async function abrir(e) {
    e.preventDefault()
    try {
      await api('/secretaria/periodos', { method: 'POST', body: form })
      setMensagem({ tipo: 'sucesso', texto: `Período de matrículas de ${form.semestre} aberto.` })
      setForm({ semestre: '', dataInicio: '', dataFim: '' })
      carregar()
    } catch (err) {
      setMensagem({ tipo: 'erro', texto: err.message })
    }
  }

  async function encerrar() {
    const p = atual.periodo
    if (
      !window.confirm(
        `Encerrar o período de ${p.semestre}?\n\nDisciplinas com menos de ${LIMITES.MIN_ALUNOS} alunos serão CANCELADAS e as demais ficarão ATIVAS. Esta ação não pode ser desfeita.`,
      )
    )
      return
    try {
      await api(`/secretaria/periodos/${p.id}/encerrar`, { method: 'POST' })
      setMensagem({ tipo: 'sucesso', texto: `Período de ${p.semestre} encerrado. Disciplinas ativadas/canceladas.` })
      carregar()
    } catch (err) {
      setMensagem({ tipo: 'erro', texto: err.message })
    }
  }

  return (
    <section>
      <Mensagem mensagem={mensagem} onFechar={() => setMensagem(null)} />

      <div className="cartao">
        <h2>Período atual</h2>
        {!atual?.periodo ? (
          <p className="aviso">Nenhum período de matrículas cadastrado.</p>
        ) : (
          <div className="periodo-atual">
            <div>
              <strong className="semestre">{atual.periodo.semestre}</strong>
              <span>
                {formatarData(atual.periodo.dataInicio)} a {formatarData(atual.periodo.dataFim)}
              </span>
              {atual.periodo.encerrado ? (
                <Etiqueta cor="neutra">Encerrado</Etiqueta>
              ) : atual.aberto ? (
                <Etiqueta cor="verde">Aberto para matrículas</Etiqueta>
              ) : (
                <Etiqueta cor="amarela">Fora das datas</Etiqueta>
              )}
            </div>
            {emAndamento && (
              <button className="botao perigo" onClick={encerrar}>
                Encerrar período
              </button>
            )}
          </div>
        )}
      </div>

      {acompanhamento.length > 0 && (
        <div className="cartao">
          <h2>Acompanhamento das disciplinas de {atual.periodo.semestre}</h2>
          <p className="aviso">
            Mínimo de {LIMITES.MIN_ALUNOS} alunos para a disciplina ficar ativa; máximo de {LIMITES.MAX_ALUNOS} alunos.
          </p>
          <div className="tabela-rolagem">
            <table>
              <thead>
                <tr>
                  <th>Código</th>
                  <th>Disciplina</th>
                  <th>Professor</th>
                  <th>Matriculados</th>
                  <th>Situação</th>
                  <th>Previsão ao encerrar</th>
                </tr>
              </thead>
              <tbody>
                {acompanhamento.map((d) => (
                  <tr key={d.id}>
                    <td>{d.codigo}</td>
                    <td>{d.nome}</td>
                    <td>{d.professorNome}</td>
                    <td>
                      {d.matriculados}/{LIMITES.MAX_ALUNOS}
                    </td>
                    <td>
                      <Etiqueta cor={COR_STATUS[d.status]}>{STATUS_DISCIPLINA[d.status]}</Etiqueta>
                    </td>
                    <td>
                      {d.status !== 'EM_MATRICULA' ? (
                        '-'
                      ) : d.matriculados >= LIMITES.MIN_ALUNOS ? (
                        <Etiqueta cor="verde">Será ativada</Etiqueta>
                      ) : (
                        <Etiqueta cor="vermelha">Será cancelada</Etiqueta>
                      )}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      )}

      <form className="cartao formulario" onSubmit={abrir}>
        <h2>Abrir novo período de matrículas</h2>
        {emAndamento && <p className="aviso">Encerre o período atual antes de abrir um novo.</p>}
        <div className="campos">
          <label>
            Semestre
            <input
              value={form.semestre}
              onChange={(e) => setForm({ ...form, semestre: e.target.value })}
              placeholder="2027/2"
              pattern="[0-9]{4}/[12]"
              title="Formato AAAA/1 ou AAAA/2"
              required
            />
          </label>
          <label>
            Data de início
            <input
              type="date"
              value={form.dataInicio}
              onChange={(e) => setForm({ ...form, dataInicio: e.target.value })}
              required
            />
          </label>
          <label>
            Data de fim
            <input
              type="date"
              value={form.dataFim}
              onChange={(e) => setForm({ ...form, dataFim: e.target.value })}
              required
            />
          </label>
        </div>
        <div className="acoes">
          <button className="botao" type="submit" disabled={emAndamento}>
            Abrir período
          </button>
        </div>
      </form>

      <div className="cartao">
        <h2>Histórico de períodos</h2>
        {periodos.length === 0 ? (
          <p className="aviso">Nenhum período cadastrado.</p>
        ) : (
          <table>
            <thead>
              <tr>
                <th>Semestre</th>
                <th>Início</th>
                <th>Fim</th>
                <th>Situação</th>
              </tr>
            </thead>
            <tbody>
              {periodos.map((p) => (
                <tr key={p.id}>
                  <td>{p.semestre}</td>
                  <td>{formatarData(p.dataInicio)}</td>
                  <td>{formatarData(p.dataFim)}</td>
                  <td>
                    <Etiqueta cor={p.encerrado ? 'neutra' : 'verde'}>{p.encerrado ? 'Encerrado' : 'Em andamento'}</Etiqueta>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>
    </section>
  )
}
