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
import br.com.timeclass.timeclass.entity.Laboratorio;
import br.com.timeclass.timeclass.service.LaboratorioService;

@Controller
@RequestMapping
public class LaboratorioController {
    @Autowired
    private LaboratorioService laboratorioService;

    // Método para salvar um laboratorio
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Laboratorio laboratorio) {
        laboratorioService.save(laboratorio);
        return "redirect:/laboratorios/listar";
    }

    // Método para listar os laboratorios
    @GetMapping("/listar")
    public String listar(Model model) {
        List<Laboratorio> laboratorios = laboratorioService.findAll();
        model.addAttribute("laboratorios", laboratorios);
        return "laboratorio/listaLaboratorios";
    }

    // Método para criar os laboratorios
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("laboratorio", new Laboratorio());
        return "laboratorio/formularioLaboratorio";
    }

    // Método para deletar os laboratorios pelo Id
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        laboratorioService.deleteById(id);
        return "redirect:/laboratorios/listar";
    }

    //Método para abrir o formulário de edição de laboratorios
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model){
        Laboratorio laboratorio = laboratorioService.findById(id);
        model.addAttribute("laboratorio", laboratorio);
        List<Disponibilidade> disponibilidade = disponibilidadeService.findAll();
        model.addAttribute("disponibilidade", disponibilidade);
        return "laboratorio/formularioLaboratorio";
    }
}
