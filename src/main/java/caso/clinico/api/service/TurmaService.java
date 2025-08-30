package caso.clinico.api.service;

import caso.clinico.api.model.Turma;
import caso.clinico.api.repository.TurmaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TurmaService {
    private final TurmaRepository turmaRepository;

    public TurmaService(TurmaRepository turmaRepository) {
        this.turmaRepository = turmaRepository;
    }

    public List<Turma> listarTodos() {
        return turmaRepository.findAll();
    }

    public Turma cadastrar(Turma turma) {
        return turmaRepository.save(turma);
    }
}
