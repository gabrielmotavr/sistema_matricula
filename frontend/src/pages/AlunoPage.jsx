import { useCallback, useEffect, useState } from 'react'
import Etiqueta from '../components/Etiqueta'
import Layout from '../components/Layout'
import Mensagem from '../components/Mensagem'
import { api } from '../services/api'
import {
  LIMITES,
  STATUS_DISCIPLINA,
  STATUS_MATRICULA,
  TIPO_MATRICULA,
  formatarData,
  formatarDataHora,
  formatarMoeda,
} from '../utils/formatos'

const COR_STATUS_DISCIPLINA = { EM_MATRICULA: 'azul', ATIVA: 'verde', CANCELADA: 'vermelha' }

// UC02, UC03, UC04 e UC05 - área do aluno
export default function AlunoPage() {
  const [periodo, setPeriodo] = useState(null)
  const [disciplinas, setDisciplinas] = useState([])
  const [matriculas, setMatriculas] = useState([])
  const [cobranca, setCobranca] = useState(null)
  const [mensagem, setMensagem] = useState(null)
  const [processando, setProcessando] = useState(null)

  // Busca período, disciplinas, matrículas e cobrança do aluno e atualiza a tela
  const carregar = useCallback(
    () =>
      Promise.all([api('/aluno/periodo'), api('/aluno/disciplinas'), api('/aluno/matriculas'), api('/aluno/cobranca')])
        .then(([p, d, m, c]) => {
          setPeriodo(p)
          setDisciplinas(d)
          setMatriculas(m)
          setCobranca(c)
        })
        .catch((e) => setMensagem({ tipo: 'erro', texto: e.message })),
    [],
  )

  useEffect(() => {
    carregar()
  }, [carregar])

  const ativas = matriculas.filter((m) => m.status === 'ATIVA')
  const qtd = {
    OBRIGATORIA: ativas.filter((m) => m.tipo === 'OBRIGATORIA').length,
    OPTATIVA: ativas.filter((m) => m.tipo === 'OPTATIVA').length,
  }
  const idsMatriculados = new Set(ativas.map((m) => m.disciplina?.id))
  const aberto = periodo?.aberto ?? false

  async function matricular(disciplina, tipo) {
    setProcessando(disciplina.id + tipo)
    try {
      await api('/aluno/matriculas', { method: 'POST', body: { disciplinaId: disciplina.id, tipo } })
      setMensagem({
        tipo: 'sucesso',
        texto: `Matrícula em ${disciplina.nome} (${TIPO_MATRICULA[tipo].toLowerCase()}) realizada. O sistema de cobranças foi notificado.`,
      })
      await carregar()
    } catch (e) {
      setMensagem({ tipo: 'erro', texto: e.message })
    } finally {
      setProcessando(null)
    }
  }

  async function cancelar(matricula) {
    if (!window.confirm(`Cancelar a matrícula em ${matricula.disciplina?.nome}?`)) return
    setProcessando(matricula.id)
    try {
      await api(`/aluno/matriculas/${matricula.id}`, { method: 'DELETE' })
      setMensagem({ tipo: 'sucesso', texto: 'Matrícula cancelada. O sistema de cobranças foi notificado.' })
      await carregar()
    } catch (e) {
      setMensagem({ tipo: 'erro', texto: e.message })
    } finally {
      setProcessando(null)
    }
  }

  // Motivo pelo qual o botão de matrícula fica desabilitado (ou null se pode matricular)
  function bloqueio(disciplina, tipo) {
    if (!aberto) return 'Período fechado'
    if (idsMatriculados.has(disciplina.id)) return 'Já matriculado'
    if (!disciplina.inscricoesAbertas) return 'Inscrições encerradas'
    if (qtd[tipo] >= LIMITES[tipo]) return `Limite de ${LIMITES[tipo]} ${tipo === 'OBRIGATORIA' ? 'obrigatórias' : 'optativas'}`
    return null
  }

  return (
    <Layout titulo="Área do Aluno">
      <PeriodoAviso periodo={periodo} />
      <Mensagem mensagem={mensagem} onFechar={() => setMensagem(null)} />

      <div className="indicadores">
        <div className="indicador">
          <span className="rotulo">Obrigatórias (1ª opção)</span>
          <strong>
            {qtd.OBRIGATORIA} / {LIMITES.OBRIGATORIA}
          </strong>
        </div>
        <div className="indicador">
          <span className="rotulo">Optativas (alternativas)</span>
          <strong>
            {qtd.OPTATIVA} / {LIMITES.OPTATIVA}
          </strong>
        </div>
        <div className="indicador">
          <span className="rotulo">Valor do semestre</span>
          <strong>{formatarMoeda(cobranca?.valorTotal)}</strong>
          {cobranca && <small>Notificado em {formatarDataHora(cobranca.dataNotificacao)}</small>}
        </div>
      </div>

      <div className="cartao">
        <h2>Minhas matrículas</h2>
        {matriculas.length === 0 ? (
          <p className="aviso">Você ainda não possui matrículas neste semestre.</p>
        ) : (
          <div className="tabela-rolagem">
            <table>
              <thead>
                <tr>
                  <th>Código</th>
                  <th>Disciplina</th>
                  <th>Professor</th>
                  <th>Tipo</th>
                  <th>Matrícula</th>
                  <th>Situação da disciplina</th>
                  <th className="col-acoes">Ações</th>
                </tr>
              </thead>
              <tbody>
                {matriculas.map((m) => (
                  <tr key={m.id} className={m.status === 'CANCELADA' ? 'apagada' : undefined}>
                    <td>{m.disciplina?.codigo}</td>
                    <td>{m.disciplina?.nome}</td>
                    <td>{m.disciplina?.professorNome}</td>
                    <td>
                      <Etiqueta cor={m.tipo === 'OBRIGATORIA' ? 'azul' : 'roxa'}>{TIPO_MATRICULA[m.tipo]}</Etiqueta>
                    </td>
                    <td>
                      <Etiqueta cor={m.status === 'ATIVA' ? 'verde' : 'neutra'}>{STATUS_MATRICULA[m.status]}</Etiqueta>
                    </td>
                    <td>
                      {m.disciplina && (
                        <Etiqueta cor={COR_STATUS_DISCIPLINA[m.disciplina.status]}>
                          {STATUS_DISCIPLINA[m.disciplina.status]}
                        </Etiqueta>
                      )}
                    </td>
                    <td className="col-acoes">
                      {m.status === 'ATIVA' && aberto && (
                        <button className="link perigo" disabled={processando === m.id} onClick={() => cancelar(m)}>
                          Cancelar
                        </button>
                      )}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>

      <div className="cartao">
        <h2>Disciplinas do currículo {periodo?.periodo?.semestre}</h2>
        {disciplinas.length === 0 ? (
          <p className="aviso">Nenhuma disciplina disponível no momento.</p>
        ) : (
          <div className="tabela-rolagem">
            <table>
              <thead>
                <tr>
                  <th>Código</th>
                  <th>Disciplina</th>
                  <th>Créditos</th>
                  <th>Professor</th>
                  <th>Valor</th>
                  <th>Vagas</th>
                  <th>Situação</th>
                  <th className="col-acoes">Matricular como</th>
                </tr>
              </thead>
              <tbody>
                {disciplinas.map((d) => (
                  <tr key={d.id}>
                    <td>{d.codigo}</td>
                    <td>{d.nome}</td>
                    <td>{d.creditos}</td>
                    <td>{d.professorNome}</td>
                    <td>{formatarMoeda(d.valor)}</td>
                    <td>
                      <BarraVagas matriculados={d.matriculados} />
                    </td>
                    <td>
                      <Etiqueta cor={COR_STATUS_DISCIPLINA[d.status]}>
                        {d.status === 'EM_MATRICULA' && !d.inscricoesAbertas ? 'Inscrições encerradas' : STATUS_DISCIPLINA[d.status]}
                      </Etiqueta>
                    </td>
                    <td className="col-acoes">
                      {['OBRIGATORIA', 'OPTATIVA'].map((tipo) => {
                        const motivo = bloqueio(d, tipo)
                        return (
                          <button
                            key={tipo}
                            className={`botao pequeno ${tipo === 'OPTATIVA' ? 'secundario' : ''}`}
                            disabled={!!motivo || processando === d.id + tipo}
                            title={motivo ?? `Matricular como ${TIPO_MATRICULA[tipo].toLowerCase()}`}
                            onClick={() => matricular(d, tipo)}
                          >
                            {TIPO_MATRICULA[tipo]}
                          </button>
                        )
                      })}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </Layout>
  )
}

function PeriodoAviso({ periodo }) {
  if (!periodo) return null
  if (!periodo.periodo) {
    return <div className="faixa fechado">Não há período de matrículas cadastrado.</div>
  }
  const { semestre, dataInicio, dataFim, encerrado } = periodo.periodo
  if (periodo.aberto) {
    return (
      <div className="faixa aberto">
        Período de matrículas de <strong>{semestre}</strong> aberto de {formatarData(dataInicio)} a {formatarData(dataFim)}.
      </div>
    )
  }
  return (
    <div className="faixa fechado">
      Período de matrículas de <strong>{semestre}</strong>{' '}
      {encerrado ? 'encerrado' : `fechado (de ${formatarData(dataInicio)} a ${formatarData(dataFim)})`}. Matrículas e
      cancelamentos não estão disponíveis.
    </div>
  )
}

function BarraVagas({ matriculados }) {
  const porcentagem = Math.min(100, (matriculados / LIMITES.MAX_ALUNOS) * 100)
  return (
    <div className="vagas" title={`${matriculados} de ${LIMITES.MAX_ALUNOS} vagas ocupadas`}>
      <div className="barra">
        <div className="preenchida" style={{ width: `${porcentagem}%` }} />
      </div>
      <small>
        {matriculados}/{LIMITES.MAX_ALUNOS}
      </small>
    </div>
  )
}
