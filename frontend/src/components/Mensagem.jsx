// Caixa de aviso de sucesso ou erro, com botão para fechar.
export default function Mensagem({ mensagem, onFechar }) {
  if (!mensagem) return null
  return (
    <div className={`mensagem ${mensagem.tipo}`} role={mensagem.tipo === 'erro' ? 'alert' : 'status'}>
      <span>{mensagem.texto}</span>
      <button className="fechar" onClick={onFechar} aria-label="Fechar">
        ×
      </button>
    </div>
  )
}
