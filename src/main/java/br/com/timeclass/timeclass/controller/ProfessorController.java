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

import br.com.timeclass.timeclass.entity.Professor;
import br.com.timeclass.timeclass.service.ProfessorService;

@Controller
@RequestMapping("/professor")
public class ProfessorController {
    @Autowired
    private ProfessorService professorService;

    // Método para salvar um professor
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Professor professor) {
        professorService.save(professor);
        return "redirect:/professors/listar";
    }

    // Método para listar os professores
    @GetMapping("/listar")
    public String listar(Model model) {
        List<Professor> professors = professorService.findAll();
        model.addAttribute("professors", professors);
        return "professor/listaProfessors";
    }

    // Método para criar os professors
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("professor", new Professor());
         List<Disponibilidade> disponibilidade = disponibilidadeService.findAll();
        model.addAttribute("disponibilidade", disponibilidade);
        return "professor/formularioProfessor";
    }

    // Método para deletar os professors pelo Id
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        professorService.deleteById(id);
        return "redirect:/professors/listar";
    }

    //Método para abrir o formulário de edição de professors
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model){
        Professor professor = professorService.findById(id);
        model.addAttribute("professor", professor);
        List<Disponibilidade> disponibilidade = disponibilidadeService.findAll();
        model.addAttribute("disponibilidade", disponibilidade);
        return "professor/formularioProfessor";
    }
}