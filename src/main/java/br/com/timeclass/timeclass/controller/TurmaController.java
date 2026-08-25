package br.com.timeclass.timeclass.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.timeclass.timeclass.entity.Turma;
import br.com.timeclass.timeclass.service.TurmaService;


@Controller
@RequestMapping("/turma")

public class TurmaController {
    @Autowired
    private TurmaService turmaService;

    // Método para salvar um turma
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Turma turma) {
        turmaService.save(turma);
        return "redirect:/turmas/listar";
    }

    // Método para listar os turmas
    @GetMapping("/listar")
    public String listar(Model model) {
        List<Turma> turmas = turmaService.findAll();
        model.addAttribute("turmas", turmas);
        return "turma/listaTurmas";
    }

    // Método para criar os turmas
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("turma", new Turma());
        List<Professor> professor = professorService.findAll();
        model.addAttribute("professor", professor);
        return "turma/formularioTurma";
    }

    // Método para deletar os turmas pelo Id
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        turmaService.deleteById(id);
        return "redirect:/turmas/listar";
    }

    //Método para abrir o formulário de edição de turmas
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model){
        Turma turma = turmaService.findById(id);
        model.addAttribute("turma", turma);
        List<Professor> professor = professorService.findAll();
        model.addAttribute("professor", professor);
        return "turma/formularioTurma";
    }
}
