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

import br.com.timeclass.timeclass.entity.Pessoa;
import br.com.timeclass.timeclass.service.PessoaService;

@Controller
@RequestMapping
public class PessoaController {
    @Autowired
    private PessoaService pessoaService;

    // Método para salvar um pessoa
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Pessoa pessoa) {
        pessoaService.save(pessoa);
        return "redirect:/pessoas/listar";
    }

    // Método para listar os pessoas
    @GetMapping("/listar")
    public String listar(Model model) {
        List<Pessoa> pessoas = pessoaService.findAll();
        model.addAttribute("pessoas", pessoas);
        return "pessoa/listaPessoas";
    }

    // Método para criar os pessoas
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("pessoa", new Pessoa());
        return "pessoa/formularioPessoa";
    }

    // Método para deletar os pessoas pelo Id
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        pessoaService.deleteById(id);
        return "redirect:/pessoas/listar";
    }

    //Método para abrir o formulário de edição de pessoas
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model){
        Pessoa pessoa = pessoaService.findById(id);
        model.addAttribute("pessoa", pessoa);
        return "pessoa/formularioPessoa";
    }
}