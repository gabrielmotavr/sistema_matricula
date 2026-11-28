import { useCallback, useEffect, useState } from 'react'
import { api } from '../services/api'
import Mensagem from './Mensagem'

/**
 * Tela genérica de cadastro (listar, criar, editar e excluir) usada pela secretaria.
 *
 * Props:
 * - titulo:   nome do cadastro (ex.: "Cursos")
 * - endpoint: rota da API (ex.: "/secretaria/cursos")
 * - campos:   [{ nome, rotulo, tipo: 'text'|'number'|'password'|'select', opcoes, obrigatorio, dica }]
 * - colunas:  [{ rotulo, valor: (item) => conteúdo }]
 * - paraFormulario: (item) => valores do formulário ao editar
 * - aoAlterar: chamado depois de salvar/excluir (para atualizar listas de outras abas)
 */
export default function CrudSecao({ titulo, endpoint, campos, colunas, paraFormulario, aoAlterar }) {
  const formularioVazio = Object.fromEntries(campos.map((c) => [c.nome, '']))
  const [itens, setItens] = useState([])
  const [form, setForm] = useState(formularioVazio)
  const [editandoId, setEditandoId] = useState(null)
  const [mensagem, setMensagem] = useState(null)
  const [enviando, setEnviando] = useState(false)

  const carregar = useCallback(() => {
    api(endpoint)
      .then(setItens)
      .catch((e) => setMensagem({ tipo: 'erro', texto: e.message }))
  }, [endpoint])

  useEffect(carregar, [carregar])

  function alterar(e) {
    setForm({ ...form, [e.target.name]: e.target.value })
  }

  function editar(item) {
    setEditandoId(item.id)
    setForm({ ...formularioVazio, ...paraFormulario(item) })
    setMensagem(null)
  }

  function limpar() {
    setEditandoId(null)
    setForm(formularioVazio)
  }

  async function salvar(e) {
    e.preventDefault()
    setEnviando(true)
    const corpo = Object.fromEntries(
      campos.map((c) => [c.nome, c.tipo === 'number' ? Number(form[c.nome]) : form[c.nome]]),
    )
    try {
      if (editandoId) {
        await api(`${endpoint}/${editandoId}`, { method: 'PUT', body: corpo })
        setMensagem({ tipo: 'sucesso', texto: 'Registro atualizado com sucesso.' })
      } else {
        await api(endpoint, { method: 'POST', body: corpo })
        setMensagem({ tipo: 'sucesso', texto: 'Registro cadastrado com sucesso.' })
      }
      limpar()
      carregar()
      aoAlterar?.()
    } catch (err) {
      setMensagem({ tipo: 'erro', texto: err.message })
    } finally {
      setEnviando(false)
    }
  }

  async function excluir(item) {
    if (!window.confirm('Confirma a exclusão deste registro?')) return
    try {
      await api(`${endpoint}/${item.id}`, { method: 'DELETE' })
      setMensagem({ tipo: 'sucesso', texto: 'Registro excluído.' })
      if (editandoId === item.id) limpar()
      carregar()
      aoAlterar?.()
    } catch (err) {
      setMensagem({ tipo: 'erro', texto: err.message })
    }
  }

  return (
    <section className="crud">
      <form className="cartao formulario" onSubmit={salvar}>
        <h2>{editandoId ? `Editar ${titulo.toLowerCase()}` : `Novo cadastro: ${titulo.toLowerCase()}`}</h2>
        <div className="campos">
          {campos.map((c) => (
            <label key={c.nome}>
              {c.rotulo}
              {c.tipo === 'select' ? (
                <select name={c.nome} value={form[c.nome]} onChange={alterar} required={c.obrigatorio}>
                  <option value="">Selecione...</option>
                  {c.opcoes.map((o) => (
                    <option key={o.valor} value={o.valor}>
                      {o.rotulo}
                    </option>
                  ))}
                </select>
              ) : (
                <input
                  name={c.nome}
                  type={c.tipo ?? 'text'}
                  value={form[c.nome]}
                  onChange={alterar}
                  required={c.obrigatorio && !(c.tipo === 'password' && editandoId)}
                  min={c.tipo === 'number' ? 0 : undefined}
                  step={c.passo}
                  placeholder={c.tipo === 'password' && editandoId ? 'Deixe vazio para manter' : c.dica}
                />
              )}
            </label>
          ))}
        </div>
        <div className="acoes">
          <button className="botao" type="submit" disabled={enviando}>
            {editandoId ? 'Salvar alterações' : 'Cadastrar'}
          </button>
          {editandoId && (
            <button className="botao secundario" type="button" onClick={limpar}>
              Cancelar edição
            </button>
          )}
        </div>
      </form>

      <Mensagem mensagem={mensagem} onFechar={() => setMensagem(null)} />

      <div className="cartao">
        <h2>
          {titulo} <small className="contador">({itens.length})</small>
        </h2>
        {itens.length === 0 ? (
          <p className="aviso">Nenhum registro cadastrado.</p>
        ) : (
          <div className="tabela-rolagem">
            <table>
              <thead>
                <tr>
                  {colunas.map((c) => (
                    <th key={c.rotulo}>{c.rotulo}</th>
                  ))}
                  <th className="col-acoes">Ações</th>
                </tr>
              </thead>
              <tbody>
                {itens.map((item) => (
                  <tr key={item.id} className={editandoId === item.id ? 'selecionada' : undefined}>
                    {colunas.map((c) => (
                      <td key={c.rotulo}>{c.valor(item)}</td>
                    ))}
                    <td className="col-acoes">
                      <button className="link" onClick={() => editar(item)}>
                        Editar
                      </button>
                      <button className="link perigo" onClick={() => excluir(item)}>
                        Excluir
                      </button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </section>
  )
}
