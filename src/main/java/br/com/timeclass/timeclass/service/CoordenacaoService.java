package br.com.timeclass.timeclass.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import br.com.timeclass.timeclass.entity.Coordenacao;
import br.com.timeclass.timeclass.repository.CoordenacaoRepository;

public class CoordenacaoService {
    @Autowired
    private CoordenacaoRepository coordenacaoRepository;
    
        // Método para salvar um Coordenacao
    public Coordenacao save(Coordenacao coordenacao) {
        return coordenacaoRepository.save(coordenacao);
    }

    // Método para listar todos os Coordenacao
    public List<Coordenacao> findAll() {
        return coordenacaoRepository.findAll();
    }

    //Método para excluir um Coordenacao pelo id
    public void deleteById(Integer id){
        coordenacaoRepository.deleteById(id);
    }

    //Método para buscar o Coordenacao pelo id
    public Coordenacao findById(Integer id){
        return coordenacaoRepository.findById(id).orElse(null);
    }
}
