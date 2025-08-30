package caso.clinico.api.service;

import caso.clinico.api.model.Professor;
import caso.clinico.api.repository.ProfessorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProfessorService {
    private final ProfessorRepository professorRepository;

    public ProfessorService(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    public List<Professor> listarTodos() {
        return professorRepository.findAll();
    }

    public Professor cadastrar(Professor professor) {
        professorRepository.findByMatricula(professor.getMatricula())
                .ifPresent(p -> { throw new RuntimeException("Matrícula já cadastrada!"); });

        return professorRepository.save(professor);
    }
}
