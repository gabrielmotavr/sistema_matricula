// Pequena etiqueta colorida para status (ex.: Ativa, Cancelada, Obrigatória).
export default function Etiqueta({ cor = 'neutra', children }) {
  return <span className={`etiqueta ${cor}`}>{children}</span>
}
