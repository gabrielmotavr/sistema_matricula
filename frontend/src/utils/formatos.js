// Funções de formatação e textos exibidos nas telas.

const moeda = new Intl.NumberFormat('pt-BR', { style: 'currency', currency: 'BRL' })

export function formatarMoeda(valor) {
  return moeda.format(Number(valor ?? 0))
}

// "2027-01-15" -> "15/01/2027"
export function formatarData(data) {
  if (!data) return '-'
  const [ano, mes, dia] = String(data).slice(0, 10).split('-')
  return `${dia}/${mes}/${ano}`
}

// "2027-01-15T10:30:00" -> "15/01/2027 10:30"
export function formatarDataHora(dataHora) {
  if (!dataHora) return '-'
  const [data, hora = ''] = String(dataHora).split('T')
  return `${formatarData(data)} ${hora.slice(0, 5)}`.trim()
}

export const TIPO_MATRICULA = {
  OBRIGATORIA: 'Obrigatória',
  OPTATIVA: 'Optativa',
}

export const STATUS_DISCIPLINA = {
  EM_MATRICULA: 'Em matrícula',
  ATIVA: 'Ativa',
  CANCELADA: 'Cancelada',
}

export const STATUS_MATRICULA = {
  ATIVA: 'Matriculado',
  CANCELADA: 'Cancelada',
}

// Limites das regras de negócio (iguais aos do back-end)
export const LIMITES = {
  OBRIGATORIA: 4,
  OPTATIVA: 2,
  MAX_ALUNOS: 60,
  MIN_ALUNOS: 3,
}
