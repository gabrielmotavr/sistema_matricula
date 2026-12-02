# 🎓 Sistema de Matrículas 👨‍💻

> [!NOTE]
> Sistema web para **informatizar as matrículas de uma universidade**: a secretaria monta o currículo do semestre, os alunos se matriculam em disciplinas obrigatórias e optativas dentro do período de matrículas, os professores consultam seus alunos e o sistema de cobranças é notificado automaticamente.

<table>
  <tr>
    <td width="800px">
      <div align="justify">
        Este projeto foi desenvolvido no <b>Laboratório 03</b> da disciplina <b>Desenvolvimento e Integração de Aplicações Web (DIAW)</b> do curso de <b>Engenharia de Software da PUC Minas</b>. O sistema permite que a <i>secretaria</i> mantenha cursos, disciplinas, professores, alunos e o currículo de cada semestre; que os <i>alunos</i> se matriculem em até <b>4 disciplinas obrigatórias</b> e <b>2 optativas</b> durante o período de matrículas; e que os <i>professores</i> consultem os alunos matriculados em cada disciplina. Ao final do período, disciplinas com menos de <b>3 alunos</b> são canceladas, e disciplinas com <b>60 alunos</b> têm as inscrições encerradas. Todo acesso exige <b>login com usuário e senha</b>.
      </div>
    </td>
    <td>
      <div>
        <img src="docs/images/logo.svg" alt="Logo do Sistema de Matrículas" width="120px"/>
      </div>
    </td>
  </tr>
</table>

---

## 🚧 Status do Projeto

[![Versão](https://img.shields.io/badge/Versão-v1.0.0-blue?style=for-the-badge)](https://github.com/gabrielmotavr/sistema_matricula)
![Status](https://img.shields.io/badge/Status-Concluído-brightgreen?style=for-the-badge)
![Testes](https://img.shields.io/badge/Testes-47_passando-brightgreen?style=for-the-badge)
![Java](https://img.shields.io/badge/Java-25-007ec6?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.x-007ec6?style=for-the-badge&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9-007ec6?style=for-the-badge&logo=apachemaven&logoColor=white)
![React](https://img.shields.io/badge/React-19-007ec6?style=for-the-badge&logo=react&logoColor=white)
![Vite](https://img.shields.io/badge/Vite-8-007ec6?style=for-the-badge&logo=vite&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-Atlas-007ec6?style=for-the-badge&logo=mongodb&logoColor=white)

| Etapa | Entrega | Status |
| :--- | :--- | :---: |
| 1 | **Modelo de Análise:** Diagrama de Casos de Uso + Histórias de Usuário | ✅ |
| 2 | **Projeto Estrutural:** Diagrama de Classes + projeto Spring Boot (classes, atributos e stubs) | ✅ |
| 3 | **Autenticação:** login para alunos, professores e secretaria | ✅ |
| 4 | **Protótipo:** funcionalidades com React + Vite e MongoDB Atlas | ✅ |
| 5 | **Correção dos diagramas:** revisão dos modelos x código (v4), arquitetura e implantação | ✅ |

---

## 📚 Índice
- [Entregas por etapa](#-entregas-por-etapa)
- [Links Úteis](#-links-úteis)
- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades Principais](#-funcionalidades-principais)
- [Modelo de Análise](#-modelo-de-análise)
  - [Diagrama de Casos de Uso](#diagrama-de-casos-de-uso)
  - [Regras de Negócio](#regras-de-negócio)
  - [Histórias de Usuário](#histórias-de-usuário)
- [Projeto Estrutural](#-projeto-estrutural)
  - [Diagrama de Classes](#diagrama-de-classes)
  - [Rastreabilidade: modelo x código](#rastreabilidade-modelo-x-código)
  - [Rastreabilidade: regras de negócio x código x testes](#rastreabilidade-regras-de-negócio-x-código-x-testes)
- [Autenticação](#-autenticação)
  - [Fluxo de Login](#fluxo-de-login)
  - [Usuários de teste](#usuários-de-teste)
- [Protótipo](#-protótipo)
  - [Funcionalidades por perfil](#funcionalidades-por-perfil)
  - [Fluxos principais](#fluxos-principais)
  - [Endpoints da API](#endpoints-da-api)
  - [Roteiro de demonstração](#roteiro-de-demonstração)
  - [Demonstração](#demonstração)
- [Arquitetura](#-arquitetura)
  - [Diagrama de Arquitetura](#diagrama-de-arquitetura)
  - [Diagrama de Implantação](#diagrama-de-implantação)
  - [Decisões e limitações](#decisões-e-limitações)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Instalação e Execução](#-instalação-e-execução)
  - [Pré-requisitos](#pré-requisitos)
  - [Configurando o MongoDB Atlas](#-configurando-o-mongodb-atlas)
  - [Variáveis de Ambiente](#-variáveis-de-ambiente)
  - [Instalação de Dependências](#-instalação-de-dependências)
  - [Como Executar a Aplicação](#-como-executar-a-aplicação)
- [Deploy](#-deploy)
- [Testes](#-testes)
- [Estrutura de Pastas](#-estrutura-de-pastas)
- [Histórico dos Modelos UML](#-histórico-dos-modelos-uml)
  - [Evolução dos modelos: inicial x final](#evolução-dos-modelos-inicial-x-final)
- [Documentações utilizadas](#-documentações-utilizadas)
- [Autores](#-autores)
- [Contribuição](#-contribuição)
- [Agradecimentos](#-agradecimentos)
- [Licença](#-licença)

---

## 📦 Entregas por etapa

Cada etapa do processo de desenvolvimento foi entregue em um commit separado, então dá para ver o projeto exatamente como estava em cada fase:

| Etapa | Entrega pedida no enunciado | Commit |
| :---: | :--- | :--- |
| 1 | Modelo de Análise: diagrama de casos de uso + histórias de usuário | [`b775f41`](https://github.com/gabrielmotavr/sistema_matricula/tree/b775f41) |
| 2 | Projeto Estrutural: diagrama de classes + projeto Spring Boot com classes, atributos e **stubs** dos métodos | [`c3c5174`](https://github.com/gabrielmotavr/sistema_matricula/tree/c3c5174) |
| 3 | Autenticação: login com validação de senha para alunos, professores e secretaria | [`1d2f9e2`](https://github.com/gabrielmotavr/sistema_matricula/tree/1d2f9e2) |
| 4 | Protótipo: funcionalidades com React + Vite e persistência no MongoDB Atlas | [`f21a42a`](https://github.com/gabrielmotavr/sistema_matricula/tree/f21a42a) |
| 5 | Correção dos diagramas: revisão modelo x código, arquitetura e implantação | [`a694400`](https://github.com/gabrielmotavr/sistema_matricula/tree/a694400) e seguintes |

---

## 🔗 Links Úteis

* 💻 **Repositório:** [github.com/gabrielmotavr/sistema_matricula](https://github.com/gabrielmotavr/sistema_matricula)
* 📐 **Modelos UML (todas as versões):** [`docs/diagramas`](docs/diagramas)
* 🔌 **Documentação da API:** [Endpoints da API](#endpoints-da-api)
* 🌐 **Demo online:** o protótipo roda localmente (veja [Como Executar a Aplicação](#-como-executar-a-aplicação)).

---

## 📝 Sobre o Projeto

Uma universidade pretende informatizar seu sistema de matrículas. Hoje o processo depende da secretaria, e o objetivo do sistema é permitir que cada perfil de usuário resolva sozinho o que precisa:

- **Por que existe:** automatizar a matrícula semestral, que envolve várias regras (limites de disciplinas por aluno, vagas por disciplina, número mínimo de alunos para a disciplina acontecer, período de matrículas).
- **Qual problema resolve:** evita controle manual de vagas e de cancelamento de disciplinas, e integra a matrícula com o sistema de cobranças da universidade.
- **Contexto:** projeto acadêmico da disciplina DIAW (PUC Minas), 2º período de Engenharia de Software.
- **Onde pode ser usado:** secretarias acadêmicas de faculdades e universidades.

---

## ✨ Funcionalidades Principais

- 🔐 **Autenticação:** login obrigatório com usuário e senha para alunos, professores e secretaria.
- 🏫 **Gestão acadêmica (Secretaria):** cadastro de cursos, disciplinas, professores e alunos.
- 🗓️ **Currículo semestral:** a secretaria gera o currículo de cada semestre.
- ⏱️ **Período de matrículas:** abertura e encerramento do período pela secretaria.
- 📝 **Matrícula (Aluno):** até 4 disciplinas obrigatórias (1ª opção) e 2 optativas (alternativas), com cancelamento durante o período.
- ✅ **Ativação de disciplinas:** ao encerrar o período, disciplinas com pelo menos 3 alunos ficam ativas; as demais são canceladas.
- 🚫 **Limite de vagas:** disciplinas com 60 alunos têm as inscrições encerradas.
- 💰 **Integração com cobranças:** o sistema de cobranças é notificado quando o aluno se matricula ou cancela, e a secretaria consulta as cobranças do semestre.
- 👨‍🏫 **Consulta do professor:** lista de alunos matriculados em cada disciplina.

---

## 🔍 Modelo de Análise

### Diagrama de Casos de Uso

<p align="center">
  <img src="docs/diagramas/v4/caso-de-uso.svg" alt="Diagrama de Casos de Uso">
</p>

> Fonte do diagrama (versão atual): [`docs/diagramas/v4/caso-de-uso.puml`](docs/diagramas/v4/caso-de-uso.puml) (PlantUML). A versão inicial está em [`v1/caso-de-uso.puml`](docs/diagramas/v1/caso-de-uso.puml).

**Atores**

| Ator | Descrição |
| :--- | :--- |
| **Usuário** | Ator genérico. Todo usuário possui login e senha. Aluno, Professor e Secretaria herdam dele. |
| **Aluno** | Consulta disciplinas, se matricula e cancela matrículas durante o período de matrículas. |
| **Professor** | Consulta os alunos matriculados nas disciplinas que leciona. |
| **Secretaria** | Mantém cursos, disciplinas, professores e alunos, gera o currículo, controla o período de matrículas e consulta as cobranças. |
| **Sistema de Cobranças** | Sistema externo, notificado quando o aluno se matricula, para cobrar as disciplinas do semestre. |

**Casos de uso**

| Código | Caso de uso | Ator(es) |
| :---: | :--- | :--- |
| UC01 | Realizar Login | Usuário (Aluno, Professor, Secretaria) |
| UC02 | Consultar Disciplinas Disponíveis | Aluno |
| UC03 | Matricular-se em Disciplina | Aluno |
| UC04 | Cancelar Matrícula | Aluno |
| UC05 | Consultar Minhas Matrículas e Valor do Semestre | Aluno |
| UC06 | Notificar Sistema de Cobranças (`<<include>>` de UC03 e UC04) | Sistema de Cobranças |
| UC07 | Consultar Alunos Matriculados por Disciplina | Professor |
| UC08 | Manter Cursos | Secretaria |
| UC09 | Manter Disciplinas | Secretaria |
| UC10 | Manter Professores | Secretaria |
| UC11 | Manter Alunos | Secretaria |
| UC12 | Gerar Currículo do Semestre | Secretaria |
| UC13 | Abrir Período de Matrículas | Secretaria |
| UC14 | Encerrar Período de Matrículas | Secretaria |
| UC15 | Ativar / Cancelar Disciplinas (`<<include>>` de UC14; inclui UC06 para recalcular cobranças) | Secretaria |
| UC16 | Consultar Cobranças do Semestre *(incluído na v4)* | Secretaria |

### Regras de Negócio

| Código | Regra |
| :---: | :--- |
| RN01 | Todo usuário precisa fazer login com usuário e senha para acessar o sistema. |
| RN02 | Cada curso tem um nome, um número de créditos e é formado por várias disciplinas. |
| RN03 | O aluno pode se matricular em no máximo **4 disciplinas obrigatórias** (1ª opção) e **2 optativas** (alternativas) por semestre. As duas categorias têm limites independentes, e a matrícula informa o tipo escolhido. |
| RN04 | Matrículas e cancelamentos só podem ser feitos **durante o período de matrículas**. |
| RN05 | Uma disciplina aceita no máximo **60 alunos**. Ao atingir esse número, as inscrições são encerradas. |
| RN06 | Ao final do período, a disciplina com **pelo menos 3 alunos** fica **ativa**; caso contrário, é **cancelada**. |
| RN07 | Após a matrícula do aluno, o **sistema de cobranças é notificado** para cobrar as disciplinas do semestre. |
| RN08 | O aluno não pode se matricular duas vezes na mesma disciplina no mesmo semestre. |
| RN09 | O aluno só pode se matricular em disciplinas que estão no currículo do semestre. |

### Histórias de Usuário

#### 🔐 Autenticação

**HU01 - Realizar login** *(UC01)*
> **Como** usuário do sistema (aluno, professor ou secretaria),
> **quero** entrar com meu usuário e senha,
> **para** acessar as funcionalidades do meu perfil com segurança.

*Critérios de aceitação:*
- Com usuário e senha corretos, o sistema libera o acesso e mostra a tela do meu perfil.
- Com usuário ou senha incorretos, o sistema mostra uma mensagem de erro e não libera o acesso.
- Sem login, nenhuma tela ou funcionalidade do sistema pode ser acessada.
- As senhas são guardadas de forma criptografada.

#### 🎓 Aluno

**HU02 - Consultar disciplinas disponíveis** *(UC02)*
> **Como** aluno,
> **quero** ver as disciplinas do currículo do semestre, com o número de vagas restantes,
> **para** escolher em quais vou me matricular.

*Critérios de aceitação:*
- São mostradas as disciplinas do currículo do semestre do período de matrículas.
- Para cada disciplina aparecem nome, créditos, professor, vagas restantes e se as inscrições estão abertas.

**HU03 - Matricular-se em disciplina obrigatória** *(UC03, UC06)*
> **Como** aluno,
> **quero** me matricular em até 4 disciplinas como 1ª opção (obrigatórias),
> **para** cursar as disciplinas que preciso no próximo semestre.

*Critérios de aceitação:*
- A matrícula só é aceita se o período de matrículas estiver aberto.
- Não é possível ter mais de 4 matrículas obrigatórias ativas no semestre.
- Não é possível se matricular em uma disciplina que já tem 60 alunos.
- Não é possível se matricular duas vezes na mesma disciplina.
- Após a matrícula, o sistema de cobranças é notificado.

**HU04 - Matricular-se em disciplina optativa** *(UC03, UC06)*
> **Como** aluno,
> **quero** me matricular em até 2 disciplinas alternativas (optativas),
> **para** ter outras opções caso alguma disciplina seja cancelada.

*Critérios de aceitação:*
- Não é possível ter mais de 2 matrículas optativas ativas no semestre.
- Valem as mesmas regras de período, vagas e duplicidade da HU03.
- Após a matrícula, o sistema de cobranças é notificado.

**HU05 - Cancelar matrícula** *(UC04, UC06)*
> **Como** aluno,
> **quero** cancelar uma matrícula feita anteriormente,
> **para** trocar de disciplina ou desistir dela.

*Critérios de aceitação:*
- O cancelamento só é aceito durante o período de matrículas.
- A vaga volta a ficar disponível para outros alunos.
- O sistema de cobranças é notificado com os novos valores do semestre.

**HU06 - Consultar minhas matrículas** *(UC05)*
> **Como** aluno,
> **quero** ver minhas matrículas do semestre, separadas em obrigatórias e optativas,
> **para** acompanhar minha grade e a situação de cada disciplina.

*Critérios de aceitação:*
- Aparecem as disciplinas, o tipo (obrigatória/optativa) e a situação (matriculado, cancelada, ativa).
- Aparece o valor total que será cobrado no semestre.

#### 👨‍🏫 Professor

**HU07 - Consultar alunos matriculados** *(UC07)*
> **Como** professor,
> **quero** ver a lista de alunos matriculados em cada disciplina que leciono,
> **para** me preparar para as turmas do semestre.

*Critérios de aceitação:*
- O professor vê apenas as disciplinas em que é o responsável.
- Para cada disciplina aparecem a quantidade e a lista de alunos (nome e matrícula).

#### 🏫 Secretaria

**HU08 - Manter cursos** *(UC08)*
> **Como** secretaria,
> **quero** cadastrar, editar, listar e excluir cursos (nome e número de créditos),
> **para** organizar as disciplinas da universidade.

*Critérios de aceitação:*
- O curso tem nome e número de créditos obrigatórios.
- O curso é composto por várias disciplinas.

**HU09 - Manter disciplinas** *(UC09)*
> **Como** secretaria,
> **quero** cadastrar, editar, listar e excluir disciplinas, informando curso, professor, créditos e valor,
> **para** manter as informações das disciplinas atualizadas.

*Critérios de aceitação:*
- A disciplina pertence a um curso e tem um professor responsável.
- O valor da disciplina é usado na cobrança do aluno.

**HU10 - Manter professores** *(UC10)*
> **Como** secretaria,
> **quero** cadastrar, editar, listar e excluir professores, com login e senha,
> **para** que eles possam acessar o sistema.

**HU11 - Manter alunos** *(UC11)*
> **Como** secretaria,
> **quero** cadastrar, editar, listar e excluir alunos, com número de matrícula, curso, login e senha,
> **para** que eles possam se matricular pelo sistema.

**HU12 - Gerar currículo do semestre** *(UC12)*
> **Como** secretaria,
> **quero** gerar o currículo de um semestre escolhendo as disciplinas ofertadas,
> **para** definir o que os alunos podem cursar.

*Critérios de aceitação:*
- O currículo é identificado pelo semestre (ex.: `2027/1`).
- Somente disciplinas do currículo podem receber matrículas no semestre.

**HU13 - Abrir período de matrículas** *(UC13)*
> **Como** secretaria,
> **quero** abrir um período de matrículas para um semestre, com data de início e fim,
> **para** que os alunos possam se matricular.

*Critérios de aceitação:*
- Só pode existir um período aberto por vez.
- Fora do período, matrículas e cancelamentos são recusados.

**HU14 - Encerrar período e ativar/cancelar disciplinas** *(UC14, UC15)*
> **Como** secretaria,
> **quero** encerrar o período de matrículas,
> **para** que o sistema defina quais disciplinas vão ocorrer no próximo semestre.

*Critérios de aceitação:*
- Disciplinas com 3 ou mais alunos ficam **ativas**.
- Disciplinas com menos de 3 alunos ficam **canceladas**, e as matrículas nelas também são canceladas.
- Depois de encerrado, o período não aceita novas matrículas nem cancelamentos.
- Os alunos que tiveram disciplinas canceladas têm a cobrança recalculada.

**HU15 - Consultar cobranças do semestre** *(UC16, incluída na v4)*
> **Como** secretaria,
> **quero** ver as cobranças enviadas ao sistema de cobranças em cada semestre,
> **para** conferir o valor que cada aluno vai pagar.

*Critérios de aceitação:*
- Para cada aluno aparecem as disciplinas, o valor total e a data da última notificação.
- Aparece o total do semestre.

---

## 🧱 Projeto Estrutural

### Diagrama de Classes

Para ficar legível, o diagrama de classes da versão atual (v4) foi dividido em três partes: o **domínio** (entidades e enumerações) e os **serviços** (divididos em dois grupos).

**1. Domínio: entidades, associações e enumerações**

<p align="center">
  <img src="docs/diagramas/v4/diagrama-de-classes.svg" alt="Diagrama de Classes - Domínio">
</p>

> Fonte: [`diagrama-de-classes.puml`](docs/diagramas/v4/diagrama-de-classes.puml) (PlantUML).

**2. Serviços de matrícula, cobrança e acesso**

<p align="center">
  <img src="docs/diagramas/v4/diagrama-de-classes-servicos.svg" alt="Diagrama de Classes - Serviços de matrícula, cobrança e acesso">
</p>

> Fonte: [`diagrama-de-classes-servicos.puml`](docs/diagramas/v4/diagrama-de-classes-servicos.puml) (PlantUML).

**3. Serviços de cadastro da secretaria**

<p align="center">
  <img src="docs/diagramas/v4/diagrama-de-classes-cadastros.svg" alt="Diagrama de Classes - Serviços de cadastro">
</p>

> Fonte: [`diagrama-de-classes-cadastros.puml`](docs/diagramas/v4/diagrama-de-classes-cadastros.puml) (PlantUML). Os serviços usam as entidades do diagrama de domínio por meio dos repositórios Spring Data MongoDB. Versões anteriores no [Histórico dos Modelos UML](#-histórico-dos-modelos-uml).

**Decisões de modelagem**

- **Herança de usuários:** `Usuario` é abstrata e concentra `nome`, `login` e `senha` (RN01). `Aluno`, `Professor` e `Secretaria` herdam dela, e cada um informa seu `Perfil`.
- **Regras no domínio:** os limites do enunciado viraram constantes nas classes (`Aluno.MAX_OBRIGATORIAS = 4`, `Aluno.MAX_OPTATIVAS = 2`, `Disciplina.MAX_ALUNOS = 60`, `Disciplina.MIN_ALUNOS = 3`). Os métodos que validam essas regras ficam nas próprias entidades.
- **Referências por id:** como o banco é o MongoDB (orientado a documentos), as associações são guardadas como ids (`cursoId`, `professorId`, `disciplinaIds`...) em vez de objetos aninhados. Assim cada coleção pode ser consultada de forma independente.
- **Sistema de cobranças como interface:** `SistemaCobranca` representa o sistema externo. A implementação `SistemaCobrancaSimulado` grava a cobrança no banco e pode ser trocada por uma integração real sem alterar quem a usa.
- **Camada de serviço:** os casos de uso que envolvem várias entidades (matricular, encerrar período, listar alunos do professor) ficam em `MatriculaService`, `PeriodoMatriculaService` e `ProfessorService`. Os cadastros da secretaria ficam em `CursoService`, `DisciplinaService`, `CadastroUsuarioService` e `CurriculoService`.
- **Contagem em vez de lista de alunos:** a disciplina não guarda a lista de alunos; o número de matriculados é contado na coleção `matriculas` (`countByDisciplinaIdAndSemestreAndStatus`). Assim não há dois lugares com a mesma informação para manter sincronizados.

### Rastreabilidade: modelo x código

| Classe do diagrama | Arquivo no projeto |
| :--- | :--- |
| `Usuario`, `Aluno`, `Professor`, `Secretaria` | [`backend/src/main/java/.../model`](backend/src/main/java/br/pucminas/sistemamatricula/model) |
| `Curso`, `Disciplina`, `Curriculo`, `PeriodoMatricula`, `Matricula`, `Cobranca` | [`backend/src/main/java/.../model`](backend/src/main/java/br/pucminas/sistemamatricula/model) |
| `Perfil`, `TipoMatricula`, `StatusMatricula`, `StatusDisciplina` | [`backend/src/main/java/.../model/enums`](backend/src/main/java/br/pucminas/sistemamatricula/model/enums) |
| `AuthService`, `SistemaCobranca`, `SistemaCobrancaSimulado`, `MatriculaService`, `PeriodoMatriculaService`, `ProfessorService`, `CursoService`, `DisciplinaService`, `CadastroUsuarioService`, `CurriculoService` | [`backend/src/main/java/.../service`](backend/src/main/java/br/pucminas/sistemamatricula/service) |
| Repositórios (Spring Data MongoDB) | [`backend/src/main/java/.../repository`](backend/src/main/java/br/pucminas/sistemamatricula/repository) |
| Controllers REST (`AuthController`, `AlunoController`, `ProfessorController`, `SecretariaCadastroController`, `SecretariaMatriculaController`) | [`backend/src/main/java/.../controller`](backend/src/main/java/br/pucminas/sistemamatricula/controller) |

### Rastreabilidade: regras de negócio x código x testes

| Regra | Onde está implementada | Teste |
| :---: | :--- | :--- |
| RN01 - Login obrigatório | `SecurityConfig`, `AuthService.autenticar`, `Usuario.validarSenha` | `AuthControllerTest`, `UsuarioTest` |
| RN03 - 4 obrigatórias + 2 optativas | `Aluno.podeMatricular`, `MatriculaService.matricular` | `RegrasDominioTest`, `MatriculaServiceTest` |
| RN04 - Somente durante o período | `PeriodoMatricula.estaAberto`, `PeriodoMatriculaService.buscarPeriodoAberto` | `RegrasDominioTest`, `PeriodoMatriculaServiceTest`, `MatriculaServiceTest` |
| RN05 - Máximo de 60 alunos | `Disciplina.inscricoesAbertas`, `MatriculaService.matricular` | `RegrasDominioTest`, `MatriculaServiceTest` |
| RN06 - Mínimo de 3 alunos | `Disciplina.definirSituacaoFinal`, `PeriodoMatriculaService.encerrarPeriodo` | `RegrasDominioTest`, `PeriodoMatriculaServiceTest` |
| RN07 - Notificar cobranças | `SistemaCobranca.notificar` (chamado por `MatriculaService` e `PeriodoMatriculaService`), `Cobranca.calcularValorTotal` | `MatriculaServiceTest`, `PeriodoMatriculaServiceTest`, `RegrasDominioTest` |
| RN08 - Sem matrícula duplicada | `MatriculaService.matricular` | `MatriculaServiceTest` |
| RN09 - Somente disciplinas do currículo | `Curriculo.contemDisciplina`, `MatriculaService.matricular` | `RegrasDominioTest`, `MatriculaServiceTest` |

---

## 🔐 Autenticação

Todo acesso ao sistema exige login com **usuário e senha** (RN01), para os três perfis: aluno, professor e secretaria.

- **Senhas criptografadas:** as senhas são gravadas no MongoDB como hash **BCrypt**, nunca em texto puro. A validação é feita em `Usuario.validarSenha(senha, encoder)`.
- **Token JWT:** após o login, a API devolve um token **JWT** assinado (HS256) com o id, o nome, o login e o perfil do usuário, válido por 8 horas. O front-end envia o token em todas as requisições no cabeçalho `Authorization: Bearer <token>`.
- **API sem sessão (stateless):** o servidor não guarda sessão. A cada requisição, o Spring Security valida a assinatura e a validade do token.
- **Controle de acesso por perfil:**

| Rota | Acesso |
| :--- | :--- |
| `POST /api/auth/login` | Pública |
| `GET /api/auth/me` | Qualquer usuário autenticado |
| `/api/aluno/**` | Somente `ALUNO` |
| `/api/professor/**` | Somente `PROFESSOR` |
| `/api/secretaria/**` | Somente `SECRETARIA` |

Sem token, ou com token inválido, a API responde **401 Unauthorized**. Com token de outro perfil, responde **403 Forbidden**. No front-end, o componente `RotaProtegida` impede abrir páginas sem login ou de outro perfil.

### Fluxo de Login

<p align="center">
  <img src="docs/diagramas/v2/sequencia-login.svg" alt="Diagrama de Sequência do Login">
</p>

> Fonte do diagrama: [`docs/diagramas/v2/sequencia-login.puml`](docs/diagramas/v2/sequencia-login.puml) (PlantUML).

### Usuários de teste

Na primeira execução, se o banco estiver vazio, o back-end cria dados de exemplo (classe `DataInitializer`): 2 cursos, 8 disciplinas, o currículo de **2027/1**, um **período de matrículas aberto** e algumas matrículas já feitas.

| Perfil | Usuário | Senha |
| :--- | :--- | :--- |
| Secretaria | `secretaria` | `secretaria123` |
| Professor | `joaopaulo`, `mariasilva`, `carlossouza` | `professor123` |
| Aluno | `gabriel` (sem matrículas), `ana`, `bruno`, `carla`, `diego`, `elisa` | `aluno123` |

> Matrículas de exemplo: **ES101** tem 4 alunos e **ES102** tem 3 (ficarão **ativas** ao encerrar o período); **ES103** tem 2 e **ES105** tem 1 (serão **canceladas**). Para recriar os dados, apague o banco `sistema_matricula` no Atlas e reinicie o back-end.

---

## 🚀 Protótipo

### Funcionalidades por perfil

**🎓 Aluno** (`/aluno`)
- Vê se o período de matrículas está aberto e até quando.
- Vê as disciplinas do currículo do semestre com professor, créditos, valor, vagas ocupadas (barra de 0 a 60) e situação.
- Matricula-se como **Obrigatória** ou **Optativa**. Os botões ficam desabilitados quando a regra não permite, e o motivo aparece ao passar o mouse ("Limite de 4 obrigatórias", "Inscrições encerradas", "Já matriculado", "Período fechado").
- Acompanha os contadores **obrigatórias x/4** e **optativas x/2** e o **valor do semestre** enviado ao sistema de cobranças.
- Cancela matrículas enquanto o período estiver aberto.

**👨‍🏫 Professor** (`/professor`)
- Escolhe o semestre e vê suas disciplinas com a quantidade de alunos e a situação.
- Clica em uma disciplina para ver a lista de alunos matriculados (nome, matrícula e login).

**🏫 Secretaria** (`/secretaria`), organizada em abas
- **Período de matrículas:** vê o período atual, abre um novo período, **encerra** o período e acompanha as disciplinas com a previsão "Será ativada / Será cancelada".
- **Currículo:** gera o currículo de um semestre escolhendo as disciplinas ofertadas.
- **Disciplinas, Cursos, Professores e Alunos:** cadastro completo (criar, listar, editar e excluir), com validações. Exemplos: login único, código de disciplina único, e não excluir um curso que tem disciplinas.
- **Cobranças:** notificações recebidas pelo sistema de cobranças, com o valor de cada aluno e o total do semestre.

### Fluxos principais

**Matricular-se em disciplina (UC03)**

<p align="center">
  <img src="docs/diagramas/v3/sequencia-matricula.svg" alt="Diagrama de sequência da matrícula">
</p>

> Fonte: [`sequencia-matricula.puml`](docs/diagramas/v3/sequencia-matricula.puml).

**Encerrar período (UC14 + UC15)**

<p align="center">
  <img src="docs/diagramas/v3/sequencia-encerrar-periodo.svg" alt="Diagrama de sequência do encerramento do período">
</p>

> Fonte: [`sequencia-encerrar-periodo.puml`](docs/diagramas/v3/sequencia-encerrar-periodo.puml).

### Endpoints da API

Todas as rotas, exceto o login, exigem o cabeçalho `Authorization: Bearer <token>`. Erros são devolvidos como `{"erro": "mensagem"}` (**400** dados inválidos, **401** sem login, **403** perfil sem permissão, **404** não encontrado, **422** regra de negócio violada).

| Método | Rota | Perfil | Descrição |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/login` | Público | Login (UC01) |
| `GET` | `/api/auth/me` | Todos | Usuário logado |
| `GET` | `/api/aluno/periodo` | Aluno | Período atual e se está aberto |
| `GET` | `/api/aluno/disciplinas` | Aluno | Disciplinas do currículo com vagas (UC02) |
| `GET` | `/api/aluno/matriculas` | Aluno | Minhas matrículas (UC05) |
| `POST` | `/api/aluno/matriculas` | Aluno | Matricular `{disciplinaId, tipo}` (UC03) |
| `DELETE` | `/api/aluno/matriculas/{id}` | Aluno | Cancelar matrícula (UC04) |
| `GET` | `/api/aluno/cobranca` | Aluno | Valor do semestre |
| `GET` | `/api/professor/semestres` | Professor | Semestres disponíveis |
| `GET` | `/api/professor/disciplinas?semestre=` | Professor | Minhas disciplinas |
| `GET` | `/api/professor/disciplinas/{id}/alunos?semestre=` | Professor | Alunos matriculados (UC07) |
| `GET/POST/PUT/DELETE` | `/api/secretaria/cursos` | Secretaria | Manter cursos (UC08) |
| `GET/POST/PUT/DELETE` | `/api/secretaria/disciplinas` | Secretaria | Manter disciplinas (UC09) |
| `GET/POST/PUT/DELETE` | `/api/secretaria/professores` | Secretaria | Manter professores (UC10) |
| `GET/POST/PUT/DELETE` | `/api/secretaria/alunos` | Secretaria | Manter alunos (UC11) |
| `GET/POST` | `/api/secretaria/curriculos` | Secretaria | Gerar currículo (UC12) |
| `GET` | `/api/secretaria/periodos` e `/periodos/atual` | Secretaria | Períodos de matrícula |
| `POST` | `/api/secretaria/periodos` | Secretaria | Abrir período (UC13) |
| `POST` | `/api/secretaria/periodos/{id}/encerrar` | Secretaria | Encerrar período (UC14 + UC15) |
| `GET` | `/api/secretaria/acompanhamento?semestre=` | Secretaria | Disciplinas do semestre com matriculados |
| `GET` | `/api/secretaria/cobrancas?semestre=` | Secretaria | Cobranças enviadas |

### Roteiro de demonstração

1. Entre como **`gabriel`**: matricule-se como obrigatória em **ES101, ES102, ES104 e ES106** e veja o botão "Obrigatória" ser bloqueado; matricule-se como optativa em **ES107 e CC201**; veja o valor do semestre subir a cada matrícula; cancele **CC201**.
2. Entre como **`joaopaulo`**: abra **ES101** e veja a lista de alunos matriculados.
3. Entre como **`secretaria`**: na aba **Cobranças**, veja as notificações; na aba **Período de matrículas**, veja a previsão de cada disciplina e clique em **Encerrar período**. ES101 e ES102 ficam **ativas**, as demais ficam **canceladas**, e as cobranças são recalculadas.
4. Volte como **`gabriel`**: as matrículas em disciplinas canceladas aparecem como canceladas e o valor caiu para ES101 + ES102.
5. Como **`secretaria`**: cadastre uma disciplina, gere o currículo de **2027/2** e abra um novo período para esse semestre.

### Demonstração

Capturas de tela do protótipo rodando com o MongoDB Atlas (imagens em [`docs/images`](docs/images)).

**Login (UC01)**

<p align="center">
  <img src="docs/images/login.png" alt="Tela de login" width="520px">
</p>

**Área do Aluno (UC02 a UC05)**

<p align="center">
  <img src="docs/images/aluno.png" alt="Área do aluno com matrículas, contadores e valor do semestre" width="900px">
</p>

**Área do Professor (UC07)**

<p align="center">
  <img src="docs/images/professor.png" alt="Área do professor com a lista de alunos de ES101" width="900px">
</p>

**Secretaria - Período de matrículas (UC13 a UC15)**

<p align="center">
  <img src="docs/images/secretaria-periodo.png" alt="Secretaria: período atual e acompanhamento das disciplinas" width="900px">
</p>

**Secretaria - Cobranças (UC16)**

<p align="center">
  <img src="docs/images/secretaria-cobrancas.png" alt="Secretaria: cobranças enviadas ao sistema de cobranças" width="900px">
</p>

**O que as telas mostram:**
- **Aluno:** faixa de período aberto, mensagem "O sistema de cobranças foi notificado" após a matrícula (RN07), contadores **3/4 obrigatórias** e **1/2 optativas** (RN03), valor do semestre e vagas ocupadas de cada disciplina (RN05).
- **Professor:** as disciplinas de João Paulo com a quantidade de alunos e a lista dos 5 alunos matriculados em ES101 (UC07).
- **Secretaria - Período:** a coluna **"Previsão ao encerrar"** aplica a RN06 antes do encerramento (ES101, ES102 e ES103 com 3 ou mais alunos "Serão ativadas"; as demais "Serão canceladas").
- **Secretaria - Cobranças:** as notificações recebidas pelo sistema de cobranças, com o valor de cada aluno e o total do semestre.

---

## 🏗 Arquitetura

O sistema é uma aplicação **cliente-servidor** em três partes: uma **SPA em React** no navegador, uma **API REST em Spring Boot** e o banco **MongoDB Atlas** na nuvem. O back-end segue a **arquitetura em camadas** (MVC sem views, pois a interface é o React):

| Camada | Pacote | Responsabilidade |
| :--- | :--- | :--- |
| Segurança | `security` | Filtro do Spring Security: valida o token JWT, aplica as permissões por perfil, CORS e BCrypt. |
| Controle | `controller` | Recebe as requisições HTTP, valida os dados de entrada (`@Valid`) e chama os serviços. Não contém regras de negócio. |
| Transferência | `dto` | Objetos de entrada e saída da API (records); nunca expõem a senha. |
| Serviço | `service` | Casos de uso: coordena entidades e repositórios e notifica o sistema de cobranças. |
| Domínio | `model` | Entidades com as regras de negócio (RN03 a RN09) em métodos próprios. |
| Persistência | `repository` | Interfaces Spring Data MongoDB; consultas geradas a partir do nome dos métodos. |
| Erros | `exception` | `GlobalExceptionHandler` converte exceções em respostas `{"erro": "..."}` com o status HTTP correto. |

**Padrões utilizados:** *Layered Architecture*, *Repository* (Spring Data), *Service Layer*, *DTO*, *Dependency Injection* (construtores), *Strategy/Adapter* para o sistema de cobranças (interface `SistemaCobranca` com a implementação `SistemaCobrancaSimulado`) e *Rich Domain Model* (regras nas entidades).

### Diagrama de Arquitetura

<p align="center">
  <img src="docs/diagramas/v4/arquitetura.svg" alt="Diagrama de Arquitetura (Componentes)">
</p>

> Fonte do diagrama: [`docs/diagramas/v4/arquitetura.puml`](docs/diagramas/v4/arquitetura.puml) (PlantUML).

### Diagrama de Implantação

<p align="center">
  <img src="docs/diagramas/v4/implantacao.svg" alt="Diagrama de Implantação">
</p>

> Fonte do diagrama: [`docs/diagramas/v4/implantacao.puml`](docs/diagramas/v4/implantacao.puml) (PlantUML).

### Decisões e limitações

| Decisão | Motivo | Limitação / trade-off |
| :--- | :--- | :--- |
| Associações guardadas como **ids** no MongoDB | Cada coleção é consultada de forma independente; o número de alunos é contado nas matrículas, sem dado duplicado. | Exige mais de uma consulta para montar telas (ex.: nome do professor). |
| **JWT** sem sessão no servidor | API stateless, simples de escalar e de consumir pelo React. | O token fica no `localStorage` e só expira após 8h (não há logout no servidor). |
| `SistemaCobranca` como **interface** | Isola o sistema externo; uma integração real substitui só a implementação. | A implementação atual é **simulada** (grava a cobrança no banco). |
| Situação (`status`) guardada na **disciplina** | Simples para o protótipo: o status vale para o semestre do período atual e é reiniciado ao abrir um novo período. | O histórico da situação de semestres antigos não é guardado na disciplina. |
| Verificação das 60 vagas antes de salvar | Regra simples e testável no domínio (`inscricoesAbertas`). | Em acessos **simultâneos** à última vaga, dois alunos poderiam passar; em produção, usar uma operação atômica no MongoDB. |
| Dados de exemplo automáticos (`DataInitializer`) | Facilita testar e apresentar. | Só roda com o banco vazio; desligue com `SEED_ENABLED=false` em produção. |

---

## 🛠 Tecnologias Utilizadas

### 💻 Front-end
* **Biblioteca:** React 19
* **Linguagem:** JavaScript (ES6+)
* **Build Tool:** Vite
* **Rotas:** React Router
* **Gerenciamento de Estado:** Context API (usuário logado)

### 🖥️ Back-end
* **Linguagem:** Java 25 (JDK 25)
* **Framework:** Spring Boot 4.0.x
* **Build e dependências:** Apache Maven
* **Banco de Dados:** MongoDB Atlas (Spring Data MongoDB)
* **Autenticação:** Spring Security + OAuth2 Resource Server (JWT), senhas com BCrypt

### 📐 Modelagem
* **Diagramas UML:** PlantUML

---

## 🔧 Instalação e Execução

### Pré-requisitos

* **Java JDK 25** (back-end Spring Boot)
* **Apache Maven 3.9+** (ou use o Maven Wrapper `mvnw` incluído no projeto)
* **Node.js 20+** e **npm** (front-end React + Vite)
* Uma conta gratuita no **[MongoDB Atlas](https://www.mongodb.com/cloud/atlas)**

### 🍃 Configurando o MongoDB Atlas

1. Crie uma conta em [mongodb.com/cloud/atlas](https://www.mongodb.com/cloud/atlas) e crie um cluster gratuito (**M0**).
2. Em **Database Access**, crie um usuário do banco com usuário e senha.
3. Em **Network Access**, adicione o seu IP (ou `0.0.0.0/0` para permitir qualquer IP durante o desenvolvimento).
4. Em **Connect → Drivers**, copie a *connection string*, que tem este formato:
   `mongodb+srv://USUARIO:SENHA@cluster0.xxxxx.mongodb.net/`
5. Use essa string na variável `MONGODB_URI`, acrescentando o nome do banco: `.../sistema_matricula`.

> As coleções (`alunos`, `professores`, `secretarias`, `cursos`, `disciplinas`...) são criadas automaticamente pelo Spring Data na primeira gravação.

### 🔑 Variáveis de Ambiente

#### 1 Back-end (Spring Boot)

Copie `backend/.env.example` para **`backend/.env`** e preencha os valores. O `.env` é lido automaticamente pelo Spring (`spring.config.import`) e **não é versionado** (está no `.gitignore`). Também é possível definir as variáveis no sistema operacional.

| Variável | Descrição | Exemplo |
| :--- | :--- | :--- |
| `MONGODB_URI` | Connection string do MongoDB Atlas. | `mongodb+srv://user:senha@cluster0.xxxxx.mongodb.net/sistema_matricula` |
| `MONGODB_DATABASE` | Nome do banco de dados. | `sistema_matricula` |
| `JWT_SECRET` | Chave secreta para assinar os tokens (mín. 32 caracteres). | `uma-frase-secreta-bem-longa-com-32-caracteres` |
| `SERVER_PORT` | Porta do back-end (opcional). | `8080` |
| `CORS_ORIGENS` | Origens do front-end autorizadas (opcional). | `http://localhost:5173` |
| `SEED_ENABLED` | Cria usuários de teste se o banco estiver vazio (opcional). | `true` |

#### 2 Front-end (React, Vite)

Em desenvolvimento **não é preciso configurar nada**: o Vite repassa as chamadas de `/api` para `http://localhost:8080` (proxy em `vite.config.js`). Em produção, crie `frontend/.env` a partir de `frontend/.env.example`:

| Variável | Descrição | Exemplo |
| :--- | :--- | :--- |
| `VITE_API_URL` | URL base do back-end em produção. | `https://minha-api.com` |

### 📦 Instalação de Dependências

1. **Clone o repositório:**

```bash
git clone https://github.com/gabrielmotavr/sistema_matricula.git
cd sistema_matricula
```

2. **Front-end (React):**

```bash
cd frontend
npm install
cd ..
```

3. **Back-end (Spring Boot):** o Maven Wrapper baixa o Maven e as dependências automaticamente.

```bash
cd backend
./mvnw clean install      # Linux/Mac
mvnw.cmd clean install    # Windows
cd ..
```

### ⚡ Como Executar a Aplicação

Execute em **dois terminais separados**.

#### Terminal 1: Back-end (Spring Boot)

```bash
cd backend
./mvnw spring-boot:run      # Linux/Mac
mvnw.cmd spring-boot:run    # Windows
```
🚀 *O back-end estará disponível em **http://localhost:8080**.*

#### Terminal 2: Front-end (React, Vite)

```bash
cd frontend
npm install
npm run dev
```
🎨 *O front-end estará disponível em **http://localhost:5173**.*

---

## 🚀 Deploy

1. **Build dos dois artefatos:**

```bash
# Front-end: gera arquivos estáticos em frontend/dist
cd frontend
npm run build

# Back-end: gera o JAR executável em backend/target
cd ../backend
./mvnw clean package
```

2. **Variáveis de produção:** no servidor do back-end, defina `MONGODB_URI`, `JWT_SECRET` (forte, com 32+ caracteres), `CORS_ORIGENS` (URL pública do front-end) e `SEED_ENABLED=false`. No front-end, defina `VITE_API_URL` com a URL pública da API **antes** do `npm run build`.

3. **Execução:**

```bash
# API Spring Boot
java -jar backend/target/sistema-matricula-0.0.1-SNAPSHOT.jar

# Front-end: sirva a pasta dist em qualquer hospedagem estática (Vercel, Netlify, Nginx...)
# ou, para testar localmente:
npx serve -s frontend/dist
```

---

## 🧪 Testes

### Back-end
```bash
cd backend
./mvnw test
```
*Ferramentas: JUnit 5, Spring Boot Test, MockMvc e Mockito.* Os testes simulam os repositórios, então **não precisam do MongoDB**.

| Classe de teste | O que verifica |
| :--- | :--- |
| `RegrasDominioTest` | Regras nas entidades: limites 4/2 (RN03), período aberto (RN04), 60 vagas (RN05), mínimo de 3 alunos (RN06), cálculo da cobrança, cancelamento. |
| `MatriculaServiceTest` | Matrícula válida notifica a cobrança; recusa fora do período, fora do currículo, duplicada, 5ª obrigatória, 3ª optativa e disciplina lotada; cancelamento. |
| `PeriodoMatriculaServiceTest` | Encerrar ativa/cancela disciplinas e recalcula cobranças; não abre período sem currículo, com outro em andamento ou com datas inválidas. |
| `UsuarioTest` | Validação de senha com BCrypt e senha nunca guardada em texto puro. |
| `AuthControllerTest` | Login correto devolve token, senha errada → 401, campos vazios → 400, rota sem token → 401, aluno acessando rota da secretaria → 403. |
| `AlunoControllerTest` | JSON do período com datas ISO, matrícula usa o id do token (201), regra violada → 422, tipo inválido → 400. |
| `SecretariaCadastroControllerTest` | Lista de alunos sem a senha, professor não acessa cadastros (403), mensagens de validação e de regra de negócio. |
| `SistemaMatriculaApplicationTests` | O contexto do Spring sobe corretamente. |

Resultado atual: **47 testes, 0 falhas**.

### Front-end
```bash
cd frontend
npm run lint
npm run build
```

---

## 📂 Estrutura de Pastas

```
.
├── README.md                         # 📘 Documentação principal do projeto.
├── LICENSE                           # ⚖️ Licença MIT.
├── template_README.md                # 📄 Template de README fornecido pelo professor.
├── docs/
│   ├── diagramas/                    # 📐 Modelos UML: fonte .puml + imagem .svg, uma pasta por versão.
│   │   ├── v1/                       # Versão inicial (análise + projeto estrutural).
│   │   │   ├── caso-de-uso.puml
│   │   │   └── diagrama-de-classes.puml
│   │   ├── v2/                       # Autenticação.
│   │   │   ├── diagrama-de-classes.puml
│   │   │   └── sequencia-login.puml
│   │   ├── v3/                       # Protótipo.
│   │   │   ├── diagrama-de-classes.puml
│   │   │   ├── sequencia-matricula.puml
│   │   │   └── sequencia-encerrar-periodo.puml
│   │   └── v4/                       # Revisão final (vigente).
│   │       ├── caso-de-uso.puml
│   │       ├── diagrama-de-classes.puml            # Domínio.
│   │       ├── diagrama-de-classes-servicos.puml   # Serviços de matrícula, cobrança e acesso.
│   │       ├── diagrama-de-classes-cadastros.puml  # Serviços de cadastro da secretaria.
│   │       ├── arquitetura.puml
│   │       └── implantacao.puml
│   └── images/                       # 📸 Logo e capturas de tela do protótipo.
│
├── frontend/                         # ⚛️ Aplicação React + Vite
│   ├── .env.example                  # 🧩 Variáveis de ambiente do front-end.
│   ├── vite.config.js                # ⚙️ Configuração do Vite (proxy /api -> 8080).
│   ├── package.json                  # 📦 Dependências e scripts.
│   └── src/
│       ├── main.jsx / App.jsx        # 🚀 Entrada da aplicação e rotas.
│       ├── components/               # 🧱 Layout, RotaProtegida, CrudSecao (cadastro genérico), Mensagem, Etiqueta.
│       ├── contexts/                 # 🔐 Contexto de autenticação (usuário logado).
│       ├── pages/                    # 📄 Login, AlunoPage, ProfessorPage e SecretariaPage.
│       │   └── secretaria/           # 🗂️ Abas: Período, Currículo e Cobranças.
│       ├── services/                 # 🔌 Cliente HTTP da API (envia o token JWT).
│       ├── utils/                    # 🛠️ Formatação (moeda, datas) e textos dos status.
│       └── index.css                 # 🎨 Estilos globais.
│
└── backend/                          # ☕ Aplicação Spring Boot (Java 25 + Maven)
    ├── .env.example                  # 🧩 Variáveis de ambiente do back-end.
    ├── pom.xml                       # 🛠️ Build e dependências.
    ├── mvnw / mvnw.cmd               # 🧰 Maven Wrapper.
    └── src/
        ├── main/java/br/pucminas/sistemamatricula/
        │   ├── SistemaMatriculaApplication.java   # 🚀 Classe principal.
        │   ├── config/               # 🔧 Dados de exemplo (DataInitializer) e relógio (ClockConfig).
        │   ├── controller/           # 🎮 Endpoints REST.
        │   ├── dto/                  # ✉️ Objetos de entrada/saída da API.
        │   ├── exception/            # 💥 Exceções e tratamento global de erros.
        │   ├── model/                # 🧬 Entidades (documentos do MongoDB).
        │   │   └── enums/            # 🏷️ Perfil, TipoMatricula, StatusMatricula, StatusDisciplina.
        │   ├── repository/           # 🗄️ Repositórios Spring Data MongoDB.
        │   ├── security/             # 🛡️ Spring Security, JWT e CORS.
        │   └── service/              # ⚙️ Regras de negócio e casos de uso.
        ├── main/resources/
        │   └── application.properties # ⚙️ Configuração (porta, MongoDB Atlas, JWT).
        └── test/java/                # 🧪 Testes.
```

---

## 🗂 Histórico dos Modelos UML

Todas as versões dos modelos ficam guardadas em [`docs/diagramas`](docs/diagramas), uma pasta por versão.

| Versão | Diagramas | Descrição |
| :---: | :--- | :--- |
| v1 | [Casos de Uso](docs/diagramas/v1/caso-de-uso.puml), [Classes](docs/diagramas/v1/diagrama-de-classes.puml) | Modelo de análise e projeto estrutural iniciais. |
| v2 | [Classes](docs/diagramas/v2/diagrama-de-classes.puml), [Sequência do Login](docs/diagramas/v2/sequencia-login.puml) | Autenticação: `Usuario.validarSenha` passou a receber o `PasswordEncoder` (a senha agora é um hash BCrypt), nova classe `AuthService` e diagrama de sequência do login. |
| v3 | [Classes](docs/diagramas/v3/diagrama-de-classes.puml), [Sequência da Matrícula](docs/diagramas/v3/sequencia-matricula.puml), [Sequência do Encerramento](docs/diagramas/v3/sequencia-encerrar-periodo.puml) | Protótipo: novos serviços de cadastro (`CursoService`, `DisciplinaService`, `CadastroUsuarioService`, `CurriculoService`); `SistemaCobranca` ganhou consultas (`consultarDoAluno`, `listarPorSemestre`); `PeriodoMatriculaService` ganhou `buscarPeriodoAtual`, `estaAbertoHoje` e `listarPeriodos` e passou a notificar a cobrança ao cancelar disciplinas; `Aluno.limite(tipo)`; multiplicidade `Cobranca → Disciplina` corrigida para `0..6` (a cobrança pode ficar sem disciplinas após cancelamentos). |
| v4 | [Casos de Uso](docs/diagramas/v4/caso-de-uso.puml), Classes: [Domínio](docs/diagramas/v4/diagrama-de-classes.puml), [Serviços](docs/diagramas/v4/diagrama-de-classes-servicos.puml) e [Cadastros](docs/diagramas/v4/diagrama-de-classes-cadastros.puml), [Arquitetura](docs/diagramas/v4/arquitetura.puml), [Implantação](docs/diagramas/v4/implantacao.puml) | Revisão final dos modelos x código: novo **UC16 - Consultar Cobranças do Semestre** (surgiu no protótipo), UC05 passou a incluir o valor do semestre, UC15 passou a incluir UC06 (recalcular cobranças); novos diagramas de **arquitetura** (componentes) e **implantação**; diagrama de classes revisado contra o código (incluídos `DisciplinaService.resumirPorId` e a constante `TAMANHO_MINIMO_SENHA`) e **dividido em três diagramas** (domínio, serviços e cadastros) para melhorar a leitura. Os diagramas de caso de uso e de sequência foram redesenhados só para ficarem legíveis, sem mudar o conteúdo. |

> Cada diagrama tem o fonte (`.puml`) e a imagem gerada (`.svg`) na mesma pasta.
>
> **Versões vigentes:** Casos de Uso **v4** · Classes **v4** (domínio, serviços e cadastros) · Sequências **v2** (login) e **v3** (matrícula e encerramento) · Arquitetura e Implantação **v4**.

### Evolução dos modelos: inicial x final

| Aspecto | Modelo inicial (v1) | Modelo final | Por que mudou |
| :--- | :--- | :--- | :--- |
| Validação de senha | `validarSenha(senha)` | `validarSenha(senha, encoder)` | A senha passou a ser guardada como hash BCrypt, que não pode ser comparado com `equals`. |
| Autenticação | Não modelada | `AuthService` + `TokenService` + `SecurityConfig` (JWT) | O login com perfil é exigido para todos os usuários; o token identifica o aluno em cada requisição. |
| Serviços | `MatriculaService`, `PeriodoMatriculaService`, `ProfessorService` | + `CursoService`, `DisciplinaService`, `CadastroUsuarioService`, `CurriculoService` | Os casos de uso "Manter..." (UC08 a UC12) precisaram de serviços próprios com validações (login único, código único, exclusões bloqueadas). |
| Sistema de cobranças | Só `notificar` | + `consultarDoAluno` e `listarPorSemestre` | O aluno precisa ver o valor do semestre, e a secretaria as cobranças (UC16). |
| Encerramento do período | Só ativa/cancela disciplinas | Também cancela as matrículas das disciplinas canceladas e recalcula as cobranças | Sem isso, o aluno continuaria sendo cobrado por uma disciplina que não vai acontecer. |
| Multiplicidade `Cobranca → Disciplina` | `1..6` | `0..6` | Após cancelamentos, a cobrança pode ficar sem disciplinas. |
| Casos de uso | 15 | 16 (UC16 - Consultar Cobranças) | Funcionalidade identificada durante o protótipo. |
| Arquitetura | Não documentada | Diagramas de componentes e de implantação | Documentar as camadas e a infraestrutura (React, Spring Boot, MongoDB Atlas). |

---

## 🔗 Documentações utilizadas

* 📖 **Enunciado:** Laboratório 03 - Sistema de Matrículas (DIAW - PUC Minas)
* 📖 **Template do README:** [template_README.md do Prof. João Paulo Aramuni](https://github.com/joaopauloaramuni/desenvolvimento-e-integracao-de-aplicacoes-web/blob/main/TEMPLATES/template_README.md)
* 📖 **Back-end:** [Spring Boot](https://docs.spring.io/spring-boot/index.html) · [Spring Data MongoDB](https://docs.spring.io/spring-data/mongodb/reference/) · [Spring Security - OAuth2 Resource Server (JWT)](https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/jwt.html)
* 📖 **Banco de dados:** [MongoDB Atlas](https://www.mongodb.com/docs/atlas/)
* 📖 **Front-end:** [React](https://react.dev/reference/react) · [Vite](https://vite.dev/config/) · [React Router](https://reactrouter.com/)
* 📖 **Modelagem:** [PlantUML](https://plantuml.com/)
* 📖 **Padrão de commits:** [Conventional Commits](https://www.conventionalcommits.org/pt-br/v1.0.0/)

---

## 👥 Autores

| 👤 Nome | 🖼️ Foto | :octocat: GitHub |
|---------|----------|-----------------|
| Gabriel Mota | <div align="center"><img src="https://github.com/gabrielmotavr.png" width="70px" height="70px"></div> | <div align="center"><a href="https://github.com/gabrielmotavr"><img src="https://joaopauloaramuni.github.io/image/github6.png" width="50px" height="50px"></a></div> |

---

## 🤝 Contribuição

1. Faça um `fork` do projeto.
2. Crie uma branch para sua feature (`git checkout -b feature/minha-feature`).
3. Faça commit das mudanças (`git commit -m 'feat: adiciona nova funcionalidade X'`), seguindo o padrão [Conventional Commits](https://www.conventionalcommits.org/pt-br/v1.0.0/).
4. Envie para a branch (`git push origin feature/minha-feature`).
5. Abra um **Pull Request**.

---

## 🙏 Agradecimentos

* [**Engenharia de Software PUC Minas**](https://www.instagram.com/engsoftwarepucminas/) - Pelo apoio institucional e estrutura acadêmica.
* [**Prof. Dr. João Paulo Aramuni**](https://github.com/joaopauloaramuni) - Pelos ensinamentos e pelo template deste README.

---

## 📄 Licença

Este projeto é distribuído sob a **[Licença MIT](LICENSE)**.

---
