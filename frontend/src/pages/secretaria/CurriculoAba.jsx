import { useCallback, useEffect, useState } from 'react'
import Mensagem from '../../components/Mensagem'
import { api } from '../../services/api'
import { formatarMoeda } from '../../utils/formatos'

// UC12 - Gerar currículo do semestre
export default function CurriculoAba({ versao }) {
  const [curriculos, setCurriculos] = useState([])
  const [disciplinas, setDisciplinas] = useState([])
  const [semestre, setSemestre] = useState('')
  const [selecionadas, setSelecionadas] = useState(new Set())
  const [mensagem, setMensagem] = useState(null)

  const carregar = useCallback(
    () =>
      Promise.all([api('/secretaria/curriculos'), api('/secretaria/disciplinas')])
        .then(([c, d]) => {
          setCurriculos(c)
          setDisciplinas(d)
        })
        .catch((e) => setMensagem({ tipo: 'erro', texto: e.message })),
    [],
  )

  useEffect(() => {
    carregar()
  }, [carregar, versao])

  function editar(curriculo) {
    setSemestre(curriculo.semestre)
    setSelecionadas(new Set(curriculo.disciplinaIds))
    setMensagem(null)
  }

  function alternar(id) {
    const novo = new Set(selecionadas)
    if (novo.has(id)) {
      novo.delete(id)
    } else {
      novo.add(id)
    }
    setSelecionadas(novo)
  }

  async function salvar(e) {
    e.preventDefault()
    try {
      await api('/secretaria/curriculos', {
        method: 'POST',
        body: { semestre, disciplinaIds: [...selecionadas] },
      })
      setMensagem({ tipo: 'sucesso', texto: `Currículo de ${semestre} salvo com ${selecionadas.size} disciplina(s).` })
      carregar()
    } catch (err) {
      setMensagem({ tipo: 'erro', texto: err.message })
    }
  }

  const nomeDisciplina = (id) => disciplinas.find((d) => d.id === id)?.codigo ?? '?'

  return (
    <section>
      <Mensagem mensagem={mensagem} onFechar={() => setMensagem(null)} />

      <form className="cartao formulario" onSubmit={salvar}>
        <h2>Gerar currículo do semestre</h2>
        <div className="campos">
          <label>
            Semestre
            <input
              value={semestre}
              onChange={(e) => setSemestre(e.target.value)}
              placeholder="2027/2"
              pattern="[0-9]{4}/[12]"
              title="Formato AAAA/1 ou AAAA/2"
              required
            />
          </label>
        </div>
        <p className="aviso">Selecione as disciplinas que serão ofertadas ({selecionadas.size} selecionada(s)):</p>
        <div className="lista-selecao">
          {disciplinas.map((d) => (
            <label key={d.id} className="opcao">
              <input type="checkbox" checked={selecionadas.has(d.id)} onChange={() => alternar(d.id)} />
              <span>
                <strong>{d.codigo}</strong> {d.nome} <small>({d.creditos} créditos, {formatarMoeda(d.valor)})</small>
              </span>
            </label>
          ))}
        </div>
        <div className="acoes">
          <button className="botao" type="submit" disabled={selecionadas.size === 0}>
            Salvar currículo
          </button>
        </div>
      </form>

      <div className="cartao">
        <h2>Currículos gerados</h2>
        {curriculos.length === 0 ? (
          <p className="aviso">Nenhum currículo gerado.</p>
        ) : (
          <table>
            <thead>
              <tr>
                <th>Semestre</th>
                <th>Disciplinas</th>
                <th className="col-acoes">Ações</th>
              </tr>
            </thead>
            <tbody>
              {curriculos.map((c) => (
                <tr key={c.id}>
                  <td>{c.semestre}</td>
                  <td>{c.disciplinaIds.map(nomeDisciplina).join(', ')}</td>
                  <td className="col-acoes">
                    <button className="link" onClick={() => editar(c)}>
                      Editar
                    </button>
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
