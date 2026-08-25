package br.com.timeclass.timeclass.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import br.com.timeclass.timeclass.entity.Disponibilidade;
import br.com.timeclass.timeclass.repository.DisponibilidadeRepository;

public class DisponibilidadeService {
    @Autowired
    private DisponibilidadeRepository disponibilidadeRepository;

     
    // Método para salvar um Disponibilidade
    public Disponibilidade save(Disponibilidade disponibilidade) {
        return disponibilidadeRepository.save(disponibilidade);
    }

    // Método para listar todos os Disponibilidade
    public List<Disponibilidade> findAll() {
        return disponibilidadeRepository.findAll();
    }

    //Método para excluir um Disponibilidade pelo id
    public void deleteById(Integer id){
        disponibilidadeRepository.deleteById(id);
    }

    //Método para buscar o Disponibilidade pelo id
    public Disponibilidade findById(Integer id){
        return disponibilidadeRepository.findById(id).orElse(null);
    }
}
