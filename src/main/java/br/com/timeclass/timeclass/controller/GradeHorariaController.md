package br.com.projetotcc.projetotcc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.projetotcc.projetotcc.entity.GradeHoraria;
import br.com.projetotcc.projetotcc.service.GradeHorariaService;

@Controller
@RequestMapping
public class GradeHorariaController {
    @Autowired
    private GradeHorariaService gradeHorariaService;

    // Método para salvar um gradehoraria
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute GradeHoraria gradehoraria) {
        gradeHorariaService.save(gradehoraria);
        return "redirect:/gradehorarias/listar";
    }

    // Método para listar os gradehorarias
    @GetMapping("/listar")
    public String listar(Model model) {
        List<GradeHoraria> gradehorarias = gradeHorariaService.findAll();
        model.addAttribute("gradehorarias", gradehorarias);
        return "gradehoraria/listaGradeHorarias";
    }

    // Método para criar os gradehorarias
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("gradehoraria", new GradeHoraria());
        return "gradehoraria/formularioGradeHoraria";
    }

    // Método para deletar os gradehorarias pelo Id
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        gradeHorariaService.deleteById(id);
        return "redirect:/gradehorarias/listar";
    }

    //Método para abrir o formulário de edição de gradehorarias
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model){
        GradeHoraria gradehoraria = gradeHorariaService.findById(id);
        model.addAttribute("gradehoraria", gradehoraria);
        return "gradehoraria/formularioGradeHoraria";
    }
}

