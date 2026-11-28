import { useCallback, useEffect, useState } from 'react'
import CrudSecao from '../components/CrudSecao'
import Etiqueta from '../components/Etiqueta'
import Layout from '../components/Layout'
import { api } from '../services/api'
import { STATUS_DISCIPLINA, formatarMoeda } from '../utils/formatos'
import CobrancasAba from './secretaria/CobrancasAba'
import CurriculoAba from './secretaria/CurriculoAba'
import PeriodoAba from './secretaria/PeriodoAba'

const ABAS = [
  { id: 'periodo', rotulo: 'Período de matrículas' },
  { id: 'curriculo', rotulo: 'Currículo' },
  { id: 'disciplinas', rotulo: 'Disciplinas' },
  { id: 'cursos', rotulo: 'Cursos' },
  { id: 'professores', rotulo: 'Professores' },
  { id: 'alunos', rotulo: 'Alunos' },
  { id: 'cobrancas', rotulo: 'Cobranças' },
]

// UC08 a UC15 - área da secretaria
export default function SecretariaPage() {
  const [aba, setAba] = useState('periodo')
  const [cursos, setCursos] = useState([])
  const [professores, setProfessores] = useState([])
  const [versao, setVersao] = useState(0)

  // Cursos e professores alimentam as listas de seleção dos outros cadastros
  const carregarApoio = useCallback(() => {
    Promise.all([api('/secretaria/cursos'), api('/secretaria/professores')])
      .then(([c, p]) => {
        setCursos(c)
        setProfessores(p)
      })
      .catch(() => {})
  }, [])

  useEffect(carregarApoio, [carregarApoio])

  function aoAlterar() {
    carregarApoio()
    setVersao((v) => v + 1)
  }

  const nomeCurso = (id) => cursos.find((c) => c.id === id)?.nome ?? '-'
  const nomeProfessor = (id) => professores.find((p) => p.id === id)?.nome ?? '-'
  const opcoesCursos = cursos.map((c) => ({ valor: c.id, rotulo: c.nome }))
  const opcoesProfessores = professores.map((p) => ({ valor: p.id, rotulo: p.nome }))

  return (
    <Layout titulo="Área da Secretaria">
      <nav className="abas" role="tablist">
        {ABAS.map((a) => (
          <button
            key={a.id}
            role="tab"
            aria-selected={aba === a.id}
            className={aba === a.id ? 'ativa' : undefined}
            onClick={() => setAba(a.id)}
          >
            {a.rotulo}
          </button>
        ))}
      </nav>

      {aba === 'periodo' && <PeriodoAba />}
      {aba === 'curriculo' && <CurriculoAba versao={versao} />}
      {aba === 'cobrancas' && <CobrancasAba />}

      {aba === 'cursos' && (
        <CrudSecao
          titulo="Cursos"
          endpoint="/secretaria/cursos"
          aoAlterar={aoAlterar}
          campos={[
            { nome: 'nome', rotulo: 'Nome', obrigatorio: true },
            { nome: 'creditos', rotulo: 'Créditos', tipo: 'number', obrigatorio: true },
          ]}
          colunas={[
            { rotulo: 'Nome', valor: (c) => c.nome },
            { rotulo: 'Créditos', valor: (c) => c.creditos },
            { rotulo: 'Disciplinas', valor: (c) => c.disciplinaIds?.length ?? 0 },
          ]}
          paraFormulario={(c) => ({ nome: c.nome, creditos: c.creditos })}
        />
      )}

      {aba === 'disciplinas' && (
        <CrudSecao
          titulo="Disciplinas"
          endpoint="/secretaria/disciplinas"
          aoAlterar={aoAlterar}
          campos={[
            { nome: 'codigo', rotulo: 'Código', obrigatorio: true, dica: 'ES101' },
            { nome: 'nome', rotulo: 'Nome', obrigatorio: true },
            { nome: 'creditos', rotulo: 'Créditos', tipo: 'number', obrigatorio: true },
            { nome: 'valor', rotulo: 'Valor (R$)', tipo: 'number', passo: '0.01', obrigatorio: true },
            { nome: 'cursoId', rotulo: 'Curso', tipo: 'select', opcoes: opcoesCursos, obrigatorio: true },
            { nome: 'professorId', rotulo: 'Professor', tipo: 'select', opcoes: opcoesProfessores, obrigatorio: true },
          ]}
          colunas={[
            { rotulo: 'Código', valor: (d) => d.codigo },
            { rotulo: 'Nome', valor: (d) => d.nome },
            { rotulo: 'Créditos', valor: (d) => d.creditos },
            { rotulo: 'Valor', valor: (d) => formatarMoeda(d.valor) },
            { rotulo: 'Curso', valor: (d) => nomeCurso(d.cursoId) },
            { rotulo: 'Professor', valor: (d) => nomeProfessor(d.professorId) },
            { rotulo: 'Situação', valor: (d) => <Etiqueta>{STATUS_DISCIPLINA[d.status]}</Etiqueta> },
          ]}
          paraFormulario={(d) => ({
            codigo: d.codigo,
            nome: d.nome,
            creditos: d.creditos,
            valor: d.valor,
            cursoId: d.cursoId,
            professorId: d.professorId,
          })}
        />
      )}

      {aba === 'professores' && (
        <CrudSecao
          titulo="Professores"
          endpoint="/secretaria/professores"
          aoAlterar={aoAlterar}
          campos={[
            { nome: 'nome', rotulo: 'Nome', obrigatorio: true },
            { nome: 'titulacao', rotulo: 'Titulação', dica: 'Mestre, Doutor...' },
            { nome: 'login', rotulo: 'Login', obrigatorio: true },
            { nome: 'senha', rotulo: 'Senha', tipo: 'password', obrigatorio: true, dica: 'Mínimo de 6 caracteres' },
          ]}
          colunas={[
            { rotulo: 'Nome', valor: (p) => p.nome },
            { rotulo: 'Titulação', valor: (p) => p.titulacao || '-' },
            { rotulo: 'Login', valor: (p) => p.login },
          ]}
          paraFormulario={(p) => ({ nome: p.nome, titulacao: p.titulacao ?? '', login: p.login, senha: '' })}
        />
      )}

      {aba === 'alunos' && (
        <CrudSecao
          titulo="Alunos"
          endpoint="/secretaria/alunos"
          aoAlterar={aoAlterar}
          campos={[
            { nome: 'nome', rotulo: 'Nome', obrigatorio: true },
            { nome: 'matricula', rotulo: 'Nº de matrícula', obrigatorio: true },
            { nome: 'cursoId', rotulo: 'Curso', tipo: 'select', opcoes: opcoesCursos, obrigatorio: true },
            { nome: 'login', rotulo: 'Login', obrigatorio: true },
            { nome: 'senha', rotulo: 'Senha', tipo: 'password', obrigatorio: true, dica: 'Mínimo de 6 caracteres' },
          ]}
          colunas={[
            { rotulo: 'Nome', valor: (a) => a.nome },
            { rotulo: 'Matrícula', valor: (a) => a.matricula },
            { rotulo: 'Curso', valor: (a) => nomeCurso(a.cursoId) },
            { rotulo: 'Login', valor: (a) => a.login },
          ]}
          paraFormulario={(a) => ({
            nome: a.nome,
            matricula: a.matricula,
            cursoId: a.cursoId ?? '',
            login: a.login,
            senha: '',
          })}
        />
      )}
    </Layout>
  )
}
