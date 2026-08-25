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

import br.com.timeclass.timeclass.entity.Agendamento;
import br.com.timeclass.timeclass.service.AgendamentoService;

@Controller
@RequestMapping
public class AgendamentoController {
    @Autowired
    private AgendamentoService agendamentoService;

      // Método para salvar um agendamento
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Agendamento agendamento) {
        agendamentoService.save(agendamento);
        return "redirect:/agendamentos/listar";
    }

    // Método para listar os agendamentos
    @GetMapping("/listar")
    public String listar(Model model) {
        List<Agendamento> agendamentos = agendamentoService.findAll();
        model.addAttribute("agendamentos", agendamentos);
        return "agendamento/listaAgendamentos";
    }

    // Método para criar os agendamentos
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("agendamento", new Agendamento());
        return "agendamento/formularioAgendamento";
    }

    // Método para deletar os agendamentos pelo Id
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        agendamentoService.deleteById(id);
        return "redirect:/agendamentos/listar";
    }

    //Método para abrir o formulário de edição de agendamentos
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model){
        Agendamento agendamento = agendamentoService.findById(id);
        model.addAttribute("agendamento", agendamento);
        return "agendamento/formularioAgendamento";
    }
}
