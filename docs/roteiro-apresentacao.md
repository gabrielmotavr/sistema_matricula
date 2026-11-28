# 🎤 Roteiro da Apresentação Final - Sistema de Matrículas

O PDF do laboratório pede que a apresentação mostre o **protótipo**, **compare com os modelos iniciais** e explique as **modificações** feitas para o software funcionar. Este roteiro segue essa ordem e cabe em cerca de 10 minutos.

---

## 1. Contexto (1 min)

- Problema: informatizar as matrículas de uma universidade.
- Atores: **Aluno**, **Professor**, **Secretaria** e o **Sistema de Cobranças** (externo).
- Stack: Java 25 + Spring Boot 4.0.10 + Maven, React 19 + Vite, MongoDB Atlas, login com JWT.

## 2. Modelo de análise (1 min)

Mostrar no README:
- **Diagrama de casos de uso** (v1 → v4).
- **Regras de negócio RN01 a RN09**, que resumem todos os números do enunciado: 4 obrigatórias, 2 optativas, mínimo de 3, máximo de 60.
- **Histórias de usuário** com critérios de aceitação.

## 3. Demonstração do protótipo (5 min)

> Antes de apresentar: apague o banco `sistema_matricula` no Atlas e reinicie o back-end para recriar os dados de exemplo.

| # | Login | O que mostrar | Regra |
| :-: | :--- | :--- | :-: |
| 1 | `gabriel` / `aluno123` | Faixa "período aberto", disciplinas com vagas, valor do semestre R$ 0,00 | RN04 |
| 2 | `gabriel` | Matricular como obrigatória em **ES101, ES102, ES104 e ES106** → o botão "Obrigatória" fica bloqueado (passe o mouse: "Limite de 4 obrigatórias") | RN03 |
| 3 | `gabriel` | Matricular como optativa em **ES107 e CC201** → "Optativa" bloqueado | RN03 |
| 4 | `gabriel` | O valor do semestre sobe a cada matrícula ("O sistema de cobranças foi notificado") | RN07 |
| 5 | `gabriel` | Cancelar a optativa **CC201** → a vaga volta e o valor cai | RN04 / RN07 |
| 6 | `joaopaulo` / `professor123` | Clicar em ES101 → lista de alunos matriculados | UC07 |
| 7 | `secretaria` / `secretaria123` | Aba **Cobranças** → notificações recebidas pelo sistema de cobranças | RN07 |
| 8 | `secretaria` | Aba **Período** → coluna "Previsão ao encerrar" → **Encerrar período** → ES101 (5 alunos) e ES102 (4) ficam **Ativas**; as demais, com menos de 3 alunos, ficam **Canceladas** | RN06 |
| 9 | `secretaria` | Aba **Cobranças** de novo → valores recalculados sem as disciplinas canceladas (o do Gabriel cai para ES101 + ES102) | RN07 |
| 10 | `gabriel` | Ver as matrículas canceladas pela secretaria e o aviso "Período encerrado"; os botões de matrícula ficam bloqueados | RN04 / RN06 |

Se sobrar tempo: tentar entrar com senha errada (mensagem de erro) e mostrar que um aluno não abre `/secretaria` (é redirecionado).

## 4. Modelo x código (2 min)

- Abrir o **diagrama de classes v4** e, ao lado, `Aluno.java` / `Disciplina.java`: os métodos têm **os mesmos nomes** (`podeMatricular`, `inscricoesAbertas`, `definirSituacaoFinal`).
- Mostrar a tabela **"Regras de negócio x código x testes"** do README.
- Mostrar o **diagrama de arquitetura**: Controller → Service → Repository → MongoDB Atlas, com o `SistemaCobranca` como interface.
- Rodar `mvnw.cmd test` → **47 testes, 0 falhas**.

## 5. Evolução dos modelos (1 min)

Mostrar a seção **"Evolução dos modelos: inicial x final"** do README:

| Versão | O que mudou e por quê |
| :-: | :--- |
| v1 → v2 | `validarSenha` passou a receber o `PasswordEncoder`: a senha virou hash BCrypt, então não dá para comparar com `equals`. Entrou o `AuthService`. |
| v2 → v3 | O protótipo precisou de serviços de cadastro; o `SistemaCobranca` ganhou consultas; o encerramento do período passou a cancelar matrículas e recalcular cobranças. Multiplicidade `Cobranca → Disciplina` corrigida para `0..6`. |
| v3 → v4 | Novo caso de uso **UC16 - Consultar Cobranças**, que surgiu no protótipo; diagrama de classes conferido contra o código (`resumirPorId`); diagramas de **arquitetura** e **implantação**. |

## Perguntas prováveis

- **Por que MongoDB guarda ids em vez de objetos?** Cada coleção é consultada de forma independente (ex.: contar matrículas de uma disciplina) e não há dados duplicados para sincronizar.
- **Como o sistema sabe quem é o aluno?** Pelo token JWT: o id vem do token, não de um parâmetro, então um aluno não consegue se matricular no lugar de outro.
- **Onde a senha fica?** Como hash BCrypt no banco; a API nunca devolve a senha (`WRITE_ONLY`).
- **O sistema de cobranças é real?** É simulado (`SistemaCobrancaSimulado`), atrás da interface `SistemaCobranca`. Uma integração real só substituiria essa classe.
- **E se dois alunos pegarem a última vaga ao mesmo tempo?** É uma limitação conhecida do protótipo (ver "Decisões e limitações" no README). A solução seria uma operação atômica no MongoDB ou um índice/contador com controle de concorrência.
