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

import br.com.timeclass.timeclass.entity.Coordenacao;
import br.com.timeclass.timeclass.service.CoordenacaoService;

@Controller
@RequestMapping
public class CoordenacaoController {
    @Autowired
    private CoordenacaoService coordenacaoService;
    
   

    // Método para salvar um coordenacao
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Coordenacao coordenacao) {
        coordenacaoService.save(coordenacao);
        return "redirect:/coordenacaos/listar";
    }

    // Método para listar os coordenacaos
    @GetMapping("/listar")
    public String listar(Model model) {
        List<Coordenacao> coordenacaos = coordenacaoService.findAll();
        model.addAttribute("coordenacaos", coordenacaos);
        return "coordenacao/listaCoordenacaos";
    }

    // Método para criar os coordenacaos
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("coordenacao", new Coordenacao());
        return "coordenacao/formularioCoordenacao";
    }

    // Método para deletar os coordenacaos pelo Id
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        coordenacaoService.deleteById(id);
        return "redirect:/coordenacaos/listar";
    }

    //Método para abrir o formulário de edição de coordenacaos
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model){
        Coordenacao coordenacao = coordenacaoService.findById(id);
        model.addAttribute("coordenacao", coordenacao);
        return "coordenacao/formularioCoordenacao";
    }
}

