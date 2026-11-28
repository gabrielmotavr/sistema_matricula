package br.pucminas.sistemamatricula.config;

import br.pucminas.sistemamatricula.model.Aluno;
import br.pucminas.sistemamatricula.model.Curriculo;
import br.pucminas.sistemamatricula.model.Curso;
import br.pucminas.sistemamatricula.model.Disciplina;
import br.pucminas.sistemamatricula.model.Matricula;
import br.pucminas.sistemamatricula.model.PeriodoMatricula;
import br.pucminas.sistemamatricula.model.Professor;
import br.pucminas.sistemamatricula.model.Secretaria;
import br.pucminas.sistemamatricula.model.enums.TipoMatricula;
import br.pucminas.sistemamatricula.repository.AlunoRepository;
import br.pucminas.sistemamatricula.repository.CurriculoRepository;
import br.pucminas.sistemamatricula.repository.CursoRepository;
import br.pucminas.sistemamatricula.repository.DisciplinaRepository;
import br.pucminas.sistemamatricula.repository.MatriculaRepository;
import br.pucminas.sistemamatricula.repository.PeriodoMatriculaRepository;
import br.pucminas.sistemamatricula.repository.ProfessorRepository;
import br.pucminas.sistemamatricula.repository.SecretariaRepository;
import br.pucminas.sistemamatricula.service.SistemaCobranca;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Cria dados de exemplo quando o banco está vazio, para ser possível testar e apresentar o sistema:
 * usuários dos três perfis, cursos, disciplinas, o currículo de 2027/1, um período de matrículas
 * aberto e algumas matrículas já realizadas. Pode ser desligado com app.seed.enabled=false.
 */
@Component
@ConditionalOnProperty(name = "app.seed.enabled", havingValue = "true", matchIfMissing = true)
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);
    private static final String SEMESTRE = "2027/1";
    private static final String SENHA_ALUNO = "aluno123";
    private static final String SENHA_PROFESSOR = "professor123";

    private final SecretariaRepository secretariaRepository;
    private final ProfessorRepository professorRepository;
    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final CurriculoRepository curriculoRepository;
    private final PeriodoMatriculaRepository periodoRepository;
    private final MatriculaRepository matriculaRepository;
    private final SistemaCobranca sistemaCobranca;
    private final PasswordEncoder encoder;
    private final Clock clock;

    public DataInitializer(SecretariaRepository secretariaRepository,
                           ProfessorRepository professorRepository,
                           AlunoRepository alunoRepository,
                           CursoRepository cursoRepository,
                           DisciplinaRepository disciplinaRepository,
                           CurriculoRepository curriculoRepository,
                           PeriodoMatriculaRepository periodoRepository,
                           MatriculaRepository matriculaRepository,
                           SistemaCobranca sistemaCobranca,
                           PasswordEncoder encoder,
                           Clock clock) {
        this.secretariaRepository = secretariaRepository;
        this.professorRepository = professorRepository;
        this.alunoRepository = alunoRepository;
        this.cursoRepository = cursoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.curriculoRepository = curriculoRepository;
        this.periodoRepository = periodoRepository;
        this.matriculaRepository = matriculaRepository;
        this.sistemaCobranca = sistemaCobranca;
        this.encoder = encoder;
        this.clock = clock;
    }

    @Override
    public void run(String... args) {
        if (secretariaRepository.findByLogin("secretaria").isEmpty()) {
            secretariaRepository.save(new Secretaria("Secretaria Acadêmica", "secretaria", encoder.encode("secretaria123")));
        }
        if (cursoRepository.count() > 0) {
            return; // dados acadêmicos já existem
        }

        // ---------- Professores ----------
        Professor joao = professor("João Paulo Aramuni", "joaopaulo", "Doutor");
        Professor maria = professor("Maria Silva", "mariasilva", "Mestre");
        Professor carlos = professor("Carlos Souza", "carlossouza", "Doutor");

        // ---------- Cursos ----------
        Curso es = cursoRepository.save(new Curso("Engenharia de Software", 200));
        Curso cc = cursoRepository.save(new Curso("Ciência da Computação", 220));

        // ---------- Disciplinas ----------
        Map<String, Disciplina> d = new LinkedHashMap<>();
        d.put("ES101", disciplina(es, "ES101", "Algoritmos e Estruturas de Dados", 4, "600.00", joao));
        d.put("ES102", disciplina(es, "ES102", "Programação Orientada a Objetos", 4, "600.00", joao));
        d.put("ES103", disciplina(es, "ES103", "Banco de Dados", 4, "550.00", maria));
        d.put("ES104", disciplina(es, "ES104", "Engenharia de Requisitos", 2, "400.00", maria));
        d.put("ES105", disciplina(es, "ES105", "Desenvolvimento Web", 4, "650.00", joao));
        d.put("ES106", disciplina(es, "ES106", "Arquitetura de Software", 4, "650.00", carlos));
        d.put("ES107", disciplina(es, "ES107", "Interação Humano-Computador", 2, "400.00", carlos));
        d.put("CC201", disciplina(cc, "CC201", "Computação em Nuvem", 4, "700.00", carlos));
        cursoRepository.save(es);
        cursoRepository.save(cc);

        // ---------- Alunos ----------
        Aluno gabriel = alunoRepository.findByLogin("gabriel").orElseGet(() ->
                new Aluno("Gabriel Mota", "gabriel", encoder.encode(SENHA_ALUNO), "2026001", null));
        gabriel.setCursoId(es.getId());
        alunoRepository.save(gabriel);
        Aluno ana = aluno("Ana Beatriz Costa", "ana", "2026002", es);
        Aluno bruno = aluno("Bruno Henrique Lima", "bruno", "2026003", es);
        Aluno carla = aluno("Carla Fernandes", "carla", "2026004", es);
        Aluno diego = aluno("Diego Martins", "diego", "2026005", cc);
        aluno("Elisa Rocha", "elisa", "2026006", cc);

        // ---------- Currículo e período de matrículas ----------
        curriculoRepository.save(new Curriculo(SEMESTRE,
                new ArrayList<>(d.values().stream().map(Disciplina::getId).toList())));
        LocalDate hoje = LocalDate.now(clock);
        periodoRepository.save(new PeriodoMatricula(SEMESTRE, hoje.minusDays(1), hoje.plusDays(30)));

        // ---------- Matrículas de exemplo ----------
        // ES101 (4 alunos) e ES102 (3 alunos) ficarão ATIVAS ao encerrar o período;
        // ES103 (2 alunos) e ES105 (1 aluno) ficarão CANCELADAS (mínimo de 3 alunos).
        matricular(ana, d.get("ES101"), TipoMatricula.OBRIGATORIA);
        matricular(ana, d.get("ES102"), TipoMatricula.OBRIGATORIA);
        matricular(ana, d.get("ES103"), TipoMatricula.OBRIGATORIA);
        matricular(ana, d.get("ES105"), TipoMatricula.OPTATIVA);
        matricular(bruno, d.get("ES101"), TipoMatricula.OBRIGATORIA);
        matricular(bruno, d.get("ES102"), TipoMatricula.OBRIGATORIA);
        matricular(bruno, d.get("ES103"), TipoMatricula.OBRIGATORIA);
        matricular(carla, d.get("ES101"), TipoMatricula.OBRIGATORIA);
        matricular(carla, d.get("ES102"), TipoMatricula.OBRIGATORIA);
        matricular(diego, d.get("ES101"), TipoMatricula.OBRIGATORIA);
        List.of(ana, bruno, carla, diego).forEach(a -> sistemaCobranca.notificar(a.getId(), SEMESTRE));

        log.info("Dados de exemplo criados. Logins: secretaria/secretaria123 | joaopaulo, mariasilva, carlossouza/{} | gabriel, ana, bruno, carla, diego, elisa/{}",
                SENHA_PROFESSOR, SENHA_ALUNO);
    }

    private Professor professor(String nome, String login, String titulacao) {
        return professorRepository.findByLogin(login).orElseGet(() ->
                professorRepository.save(new Professor(nome, login, encoder.encode(SENHA_PROFESSOR), titulacao)));
    }

    private Aluno aluno(String nome, String login, String matricula, Curso curso) {
        return alunoRepository.findByLogin(login).orElseGet(() ->
                alunoRepository.save(new Aluno(nome, login, encoder.encode(SENHA_ALUNO), matricula, curso.getId())));
    }

    private Disciplina disciplina(Curso curso, String codigo, String nome, int creditos, String valor, Professor professor) {
        Disciplina disciplina = disciplinaRepository.save(
                new Disciplina(codigo, nome, creditos, new BigDecimal(valor), curso.getId(), professor.getId()));
        curso.adicionarDisciplina(disciplina.getId());
        return disciplina;
    }

    private void matricular(Aluno aluno, Disciplina disciplina, TipoMatricula tipo) {
        matriculaRepository.save(new Matricula(aluno.getId(), disciplina.getId(), SEMESTRE, tipo));
    }
}
