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
        <img src="https://joaopauloaramuni.github.io/image/logo_ES_vertical.png" alt="Logo do Projeto" width="120px"/>
      </div>
    </td>
  </tr>
</table>

---

## 🚧 Status do Projeto

[![Versão](https://img.shields.io/badge/Versão-v0.2.0-blue?style=for-the-badge)](https://github.com/gabrielmotavr/sistema_matricula)
![Status](https://img.shields.io/badge/Status-Em_desenvolvimento-yellow?style=for-the-badge)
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
| 3 | **Autenticação:** login para alunos, professores e secretaria | ⏳ |
| 4 | **Protótipo:** funcionalidades com React + Vite e MongoDB Atlas | ⏳ |
| 5 | **Correção dos diagramas** conforme feedback | ⏳ |

---

## 📚 Índice
- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades Principais](#-funcionalidades-principais)
- [Modelo de Análise](#-modelo-de-análise)
  - [Diagrama de Casos de Uso](#diagrama-de-casos-de-uso)
  - [Regras de Negócio](#regras-de-negócio)
  - [Histórias de Usuário](#histórias-de-usuário)
- [Projeto Estrutural](#-projeto-estrutural)
  - [Diagrama de Classes](#diagrama-de-classes)
  - [Rastreabilidade: modelo x código](#rastreabilidade-modelo-x-código)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Estrutura de Pastas](#-estrutura-de-pastas)
- [Histórico dos Modelos UML](#-histórico-dos-modelos-uml)
- [Autores](#-autores)
- [Agradecimentos](#-agradecimentos)
- [Licença](#-licença)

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
- 💰 **Integração com cobranças:** o sistema de cobranças é notificado quando o aluno se matricula.
- 👨‍🏫 **Consulta do professor:** lista de alunos matriculados em cada disciplina.

---

## 🔍 Modelo de Análise

### Diagrama de Casos de Uso

<p align="center">
  <img src="https://www.plantuml.com/plantuml/proxy?cache=no&src=https://raw.githubusercontent.com/gabrielmotavr/sistema_matricula/main/docs/diagramas/v1/caso-de-uso.puml" alt="Diagrama de Casos de Uso">
</p>

> Fonte do diagrama: [`docs/diagramas/v1/caso-de-uso.puml`](docs/diagramas/v1/caso-de-uso.puml) (PlantUML).

**Atores**

| Ator | Descrição |
| :--- | :--- |
| **Usuário** | Ator genérico. Todo usuário possui login e senha. Aluno, Professor e Secretaria herdam dele. |
| **Aluno** | Consulta disciplinas, se matricula e cancela matrículas durante o período de matrículas. |
| **Professor** | Consulta os alunos matriculados nas disciplinas que leciona. |
| **Secretaria** | Mantém cursos, disciplinas, professores e alunos, gera o currículo e controla o período de matrículas. |
| **Sistema de Cobranças** | Sistema externo, notificado quando o aluno se matricula, para cobrar as disciplinas do semestre. |

**Casos de uso**

| Código | Caso de uso | Ator(es) |
| :---: | :--- | :--- |
| UC01 | Realizar Login | Usuário (Aluno, Professor, Secretaria) |
| UC02 | Consultar Disciplinas Disponíveis | Aluno |
| UC03 | Matricular-se em Disciplina | Aluno |
| UC04 | Cancelar Matrícula | Aluno |
| UC05 | Consultar Minhas Matrículas | Aluno |
| UC06 | Notificar Sistema de Cobranças (`<<include>>` de UC03 e UC04) | Sistema de Cobranças |
| UC07 | Consultar Alunos Matriculados por Disciplina | Professor |
| UC08 | Manter Cursos | Secretaria |
| UC09 | Manter Disciplinas | Secretaria |
| UC10 | Manter Professores | Secretaria |
| UC11 | Manter Alunos | Secretaria |
| UC12 | Gerar Currículo do Semestre | Secretaria |
| UC13 | Abrir Período de Matrículas | Secretaria |
| UC14 | Encerrar Período de Matrículas | Secretaria |
| UC15 | Ativar / Cancelar Disciplinas (`<<include>>` de UC14) | Secretaria |

### Regras de Negócio

| Código | Regra |
| :---: | :--- |
| RN01 | Todo usuário precisa fazer login com usuário e senha para acessar o sistema. |
| RN02 | Cada curso tem um nome, um número de créditos e é formado por várias disciplinas. |
| RN03 | O aluno pode se matricular em no máximo **4 disciplinas obrigatórias** (1ª opção) e **2 optativas** (alternativas) por semestre. |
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

---

## 🧱 Projeto Estrutural

### Diagrama de Classes

<p align="center">
  <img src="https://www.plantuml.com/plantuml/proxy?cache=no&src=https://raw.githubusercontent.com/gabrielmotavr/sistema_matricula/main/docs/diagramas/v1/diagrama-de-classes.puml" alt="Diagrama de Classes">
</p>

> Fonte do diagrama: [`docs/diagramas/v1/diagrama-de-classes.puml`](docs/diagramas/v1/diagrama-de-classes.puml) (PlantUML).

**Decisões de modelagem**

- **Herança de usuários:** `Usuario` é abstrata e concentra `nome`, `login` e `senha` (RN01). `Aluno`, `Professor` e `Secretaria` herdam dela, e cada um informa seu `Perfil`.
- **Regras no domínio:** os limites do enunciado viraram constantes nas classes (`Aluno.MAX_OBRIGATORIAS = 4`, `Aluno.MAX_OPTATIVAS = 2`, `Disciplina.MAX_ALUNOS = 60`, `Disciplina.MIN_ALUNOS = 3`). Os métodos que validam essas regras ficam nas próprias entidades.
- **Referências por id:** como o banco é o MongoDB (orientado a documentos), as associações são guardadas como ids (`cursoId`, `professorId`, `disciplinaIds`...) em vez de objetos aninhados. Assim cada coleção pode ser consultada de forma independente.
- **Sistema de cobranças como interface:** `SistemaCobranca` representa o sistema externo. A implementação `SistemaCobrancaSimulado` grava a cobrança no banco e pode ser trocada por uma integração real sem alterar quem a usa.
- **Camada de serviço:** os casos de uso que envolvem várias entidades (matricular, encerrar período, listar alunos do professor) ficam em `MatriculaService`, `PeriodoMatriculaService` e `ProfessorService`.

### Rastreabilidade: modelo x código

| Classe do diagrama | Arquivo no projeto |
| :--- | :--- |
| `Usuario`, `Aluno`, `Professor`, `Secretaria` | [`backend/src/main/java/.../model`](backend/src/main/java/br/pucminas/sistemamatricula/model) |
| `Curso`, `Disciplina`, `Curriculo`, `PeriodoMatricula`, `Matricula`, `Cobranca` | [`backend/src/main/java/.../model`](backend/src/main/java/br/pucminas/sistemamatricula/model) |
| `Perfil`, `TipoMatricula`, `StatusMatricula`, `StatusDisciplina` | [`backend/src/main/java/.../model/enums`](backend/src/main/java/br/pucminas/sistemamatricula/model/enums) |
| `SistemaCobranca`, `SistemaCobrancaSimulado`, `MatriculaService`, `PeriodoMatriculaService`, `ProfessorService` | [`backend/src/main/java/.../service`](backend/src/main/java/br/pucminas/sistemamatricula/service) |
| Repositórios (Spring Data MongoDB) | [`backend/src/main/java/.../repository`](backend/src/main/java/br/pucminas/sistemamatricula/repository) |

> [!NOTE]
> Nesta etapa os métodos de negócio são **stubs**: têm a assinatura do diagrama, mas o corpo lança `UnsupportedOperationException`. Eles serão implementados na etapa do protótipo.

---

## 🛠 Tecnologias Utilizadas

### 💻 Front-end
* **Biblioteca:** React 19
* **Linguagem:** JavaScript (ES6+)
* **Build Tool:** Vite

### 🖥️ Back-end
* **Linguagem:** Java 25 (JDK 25)
* **Framework:** Spring Boot 4.0.x
* **Build e dependências:** Apache Maven
* **Banco de Dados:** MongoDB Atlas (Spring Data MongoDB)
* **Autenticação:** Spring Security (login com usuário e senha)

### 📐 Modelagem
* **Diagramas UML:** PlantUML

---

## 📂 Estrutura de Pastas

```
.
├── README.md                         # 📘 Documentação principal do projeto.
├── docs/
│   └── diagramas/                    # 📐 Modelos UML (PlantUML), uma pasta por versão.
│       └── v1/
│           ├── caso-de-uso.puml
│           └── diagrama-de-classes.puml
│
└── backend/                          # ☕ Aplicação Spring Boot (Java 25 + Maven)
    ├── pom.xml                       # 🛠️ Build e dependências.
    ├── mvnw / mvnw.cmd               # 🧰 Maven Wrapper.
    └── src/
        ├── main/java/br/pucminas/sistemamatricula/
        │   ├── SistemaMatriculaApplication.java   # 🚀 Classe principal.
        │   ├── model/                # 🧬 Entidades (documentos do MongoDB).
        │   │   └── enums/            # 🏷️ Perfil, TipoMatricula, StatusMatricula, StatusDisciplina.
        │   ├── repository/           # 🗄️ Repositórios Spring Data MongoDB.
        │   └── service/              # ⚙️ Regras de negócio e casos de uso.
        ├── main/resources/
        │   └── application.properties # ⚙️ Configuração (porta, MongoDB Atlas).
        └── test/java/                # 🧪 Testes.
```

---

## 🗂 Histórico dos Modelos UML

Todas as versões dos modelos ficam guardadas em [`docs/diagramas`](docs/diagramas), uma pasta por versão.

| Versão | Diagramas | Descrição |
| :---: | :--- | :--- |
| v1 | [Casos de Uso](docs/diagramas/v1/caso-de-uso.puml), [Classes](docs/diagramas/v1/diagrama-de-classes.puml) | Modelo de análise e projeto estrutural iniciais. |

---

## 👥 Autores

| 👤 Nome | :octocat: GitHub |
|---------|-----------------|
| Gabriel Mota | <a href="https://github.com/gabrielmotavr">gabrielmotavr</a> |

---

## 🙏 Agradecimentos

* [**Engenharia de Software PUC Minas**](https://www.instagram.com/engsoftwarepucminas/) - Pelo apoio institucional e estrutura acadêmica.
* [**Prof. Dr. João Paulo Aramuni**](https://github.com/joaopauloaramuni) - Pelos ensinamentos e pelo template deste README.

---

## 📄 Licença

Este projeto é distribuído sob a **Licença MIT**.

---
