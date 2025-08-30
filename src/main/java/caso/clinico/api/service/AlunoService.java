package caso.clinico.api.service;

import caso.clinico.api.model.Aluno;
import caso.clinico.api.repository.AlunoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AlunoService {
    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public List<Aluno> listarTodos() {
        return alunoRepository.findAll();
    }

    public Aluno cadastrar(Aluno aluno) {
        alunoRepository.findByMatricula(aluno.getMatricula())
                .ifPresent(a -> { throw new RuntimeException("Matrícula já cadastrada!"); });

        return alunoRepository.save(aluno);
    }
}