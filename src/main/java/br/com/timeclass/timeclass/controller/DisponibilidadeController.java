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

import br.com.timeclass.timeclass.entity.Disponibilidade;
import br.com.timeclass.timeclass.service.DisponibilidadeService;

@Controller
@RequestMapping
public class DisponibilidadeController {
    @Autowired
    private DisponibilidadeService disponibilidadeService;

    // Método para salvar um disponibilidade
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Disponibilidade disponibilidade) {
        disponibilidadeService.save(disponibilidade);
        return "redirect:/disponibilidades/listar";
    }

    // Método para listar os disponibilidades
    @GetMapping("/listar")
    public String listar(Model model) {
        List<Disponibilidade> disponibilidades = disponibilidadeService.findAll();
        model.addAttribute("disponibilidades", disponibilidades);
        return "disponibilidade/listaDisponibilidades";
    }

    // Método para criar os disponibilidades
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("disponibilidade", new Disponibilidade());
        return "disponibilidade/formularioDisponibilidade";
    }

    // Método para deletar os disponibilidades pelo Id
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        disponibilidadeService.deleteById(id);
        return "redirect:/disponibilidades/listar";
    }

    //Método para abrir o formulário de edição de disponibilidades
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model){
        Disponibilidade disponibilidade = disponibilidadeService.findById(id);
        model.addAttribute("disponibilidade", disponibilidade);
        return "disponibilidade/formularioDisponibilidade";
    }
}
