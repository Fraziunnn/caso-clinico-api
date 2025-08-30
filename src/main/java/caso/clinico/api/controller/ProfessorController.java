package caso.clinico.api.controller;

import caso.clinico.api.model.Professor;
import caso.clinico.api.service.ProfessorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professores")
public class ProfessorController {
    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    @GetMapping
    public List<Professor> listarTodos() {
        return professorService.listarTodos();
    }

    @PostMapping
    public Professor cadastrar(@RequestBody Professor professor) {
        return professorService.cadastrar(professor);
    }
}
