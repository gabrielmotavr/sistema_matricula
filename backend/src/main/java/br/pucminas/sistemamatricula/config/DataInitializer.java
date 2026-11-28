package br.pucminas.sistemamatricula.config;

import br.pucminas.sistemamatricula.model.Aluno;
import br.pucminas.sistemamatricula.model.Professor;
import br.pucminas.sistemamatricula.model.Secretaria;
import br.pucminas.sistemamatricula.repository.AlunoRepository;
import br.pucminas.sistemamatricula.repository.ProfessorRepository;
import br.pucminas.sistemamatricula.repository.SecretariaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Cria usuários iniciais quando o banco está vazio, para ser possível fazer o primeiro login.
 * Pode ser desligado com app.seed.enabled=false.
 */
@Component
@ConditionalOnProperty(name = "app.seed.enabled", havingValue = "true", matchIfMissing = true)
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final SecretariaRepository secretariaRepository;
    private final ProfessorRepository professorRepository;
    private final AlunoRepository alunoRepository;
    private final PasswordEncoder encoder;

    public DataInitializer(SecretariaRepository secretariaRepository,
                           ProfessorRepository professorRepository,
                           AlunoRepository alunoRepository,
                           PasswordEncoder encoder) {
        this.secretariaRepository = secretariaRepository;
        this.professorRepository = professorRepository;
        this.alunoRepository = alunoRepository;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        if (secretariaRepository.count() > 0) {
            return;
        }
        secretariaRepository.save(new Secretaria("Secretaria Acadêmica", "secretaria", encoder.encode("secretaria123")));
        professorRepository.save(new Professor("João Paulo Aramuni", "joaopaulo", encoder.encode("professor123"), "Doutor"));
        alunoRepository.save(new Aluno("Gabriel Mota", "gabriel", encoder.encode("aluno123"), "2026001", null));
        log.info("Usuários iniciais criados: secretaria/secretaria123, joaopaulo/professor123, gabriel/aluno123");
    }
}
