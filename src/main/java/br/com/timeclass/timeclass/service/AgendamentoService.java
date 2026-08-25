package br.com.timeclass.timeclass.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import br.com.timeclass.timeclass.entity.Agendamento;
import br.com.timeclass.timeclass.repository.AgendamentoRepository;

public class AgendamentoService {
    @Autowired
    private AgendamentoRepository agendamentoRepository;

       // Método para salvar um Agendamento
    public Agendamento save(Agendamento agendamento) {
        return agendamentoRepository.save(agendamento);
    }

    // Método para listar todos os Agendamento
    public List<Agendamento> findAll() {
        return agendamentoRepository.findAll();
    }

    //Método para excluir um Agendamento pelo id
    public void deleteById(Integer id){
        agendamentoRepository.deleteById(id);
    }

    //Método para buscar o Agendamento pelo id
    public Agendamento findById(Integer id){
        return agendamentoRepository.findById(id).orElse(null);
    }

}
