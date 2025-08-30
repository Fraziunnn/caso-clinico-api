package caso.clinico.api.controller;

import caso.clinico.api.model.Turma;
import caso.clinico.api.service.TurmaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/turmas")
public class TurmaController {
    private final TurmaService turmaService;

    public TurmaController(TurmaService turmaService) {
        this.turmaService = turmaService;
    }

    @GetMapping
    public List<Turma> listarTodos() {
        return turmaService.listarTodos();
    }

    @PostMapping
    public Turma cadastrar(@RequestBody Turma turma) {
        return turmaService.cadastrar(turma);
    }
}
