import { useEffect, useState } from 'react'
import Etiqueta from '../components/Etiqueta'
import Layout from '../components/Layout'
import Mensagem from '../components/Mensagem'
import { api } from '../services/api'
import { LIMITES, STATUS_DISCIPLINA } from '../utils/formatos'

const COR_STATUS = { EM_MATRICULA: 'azul', ATIVA: 'verde', CANCELADA: 'vermelha' }

// UC07 - Consultar alunos matriculados por disciplina
export default function ProfessorPage() {
  const [semestres, setSemestres] = useState([])
  const [semestre, setSemestre] = useState('')
  const [disciplinas, setDisciplinas] = useState([])
  const [selecionada, setSelecionada] = useState(null)
  const [alunos, setAlunos] = useState([])
  const [mensagem, setMensagem] = useState(null)

  useEffect(() => {
    api('/professor/semestres')
      .then((lista) => {
        setSemestres(lista)
        setSemestre(lista[0] ?? '')
      })
      .catch((e) => setMensagem({ tipo: 'erro', texto: e.message }))
  }, [])

  useEffect(() => {
    if (!semestre) return
    api(`/professor/disciplinas?semestre=${encodeURIComponent(semestre)}`)
      .then((lista) => {
        setDisciplinas(lista)
        setSelecionada(null)
        setAlunos([])
      })
      .catch((e) => setMensagem({ tipo: 'erro', texto: e.message }))
  }, [semestre])

  async function verAlunos(disciplina) {
    setSelecionada(disciplina)
    try {
      setAlunos(await api(`/professor/disciplinas/${disciplina.id}/alunos?semestre=${encodeURIComponent(semestre)}`))
    } catch (e) {
      setMensagem({ tipo: 'erro', texto: e.message })
    }
  }

  return (
    <Layout titulo="Área do Professor">
      <Mensagem mensagem={mensagem} onFechar={() => setMensagem(null)} />

      <div className="barra-filtro">
        <label>
          Semestre
          <select value={semestre} onChange={(e) => setSemestre(e.target.value)}>
            {semestres.length === 0 && <option value="">Nenhum semestre</option>}
            {semestres.map((s) => (
              <option key={s} value={s}>
                {s}
              </option>
            ))}
          </select>
        </label>
      </div>

      <h2>Minhas disciplinas</h2>
      {disciplinas.length === 0 ? (
        <p className="aviso">Você não é responsável por nenhuma disciplina.</p>
      ) : (
        <div className="grade-cartoes">
          {disciplinas.map((d) => (
            <button
              key={d.id}
              className={`cartao cartao-disciplina ${selecionada?.id === d.id ? 'ativo' : ''}`}
              onClick={() => verAlunos(d)}
            >
              <span className="codigo">{d.codigo}</span>
              <strong>{d.nome}</strong>
              <span className="detalhe">
                {d.matriculados} aluno(s) de {LIMITES.MAX_ALUNOS}
              </span>
              <Etiqueta cor={COR_STATUS[d.status]}>{STATUS_DISCIPLINA[d.status]}</Etiqueta>
            </button>
          ))}
        </div>
      )}

      {selecionada && (
        <div className="cartao">
          <h2>
            Alunos matriculados em {selecionada.nome} <small className="contador">({alunos.length})</small>
          </h2>
          {selecionada.status === 'EM_MATRICULA' && alunos.length < LIMITES.MIN_ALUNOS && (
            <p className="aviso">
              Atenção: a disciplina precisa de pelo menos {LIMITES.MIN_ALUNOS} alunos ao final do período para não ser
              cancelada.
            </p>
          )}
          {alunos.length === 0 ? (
            <p className="aviso">Nenhum aluno matriculado.</p>
          ) : (
            <table>
              <thead>
                <tr>
                  <th>#</th>
                  <th>Nome</th>
                  <th>Matrícula</th>
                  <th>Login</th>
                </tr>
              </thead>
              <tbody>
                {alunos.map((a, i) => (
                  <tr key={a.id}>
                    <td>{i + 1}</td>
                    <td>{a.nome}</td>
                    <td>{a.matricula}</td>
                    <td>{a.login}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          )}
        </div>
      )}
    </Layout>
  )
}
