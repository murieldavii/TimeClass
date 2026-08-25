package br.com.timeclass.timeclass.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.timeclass.timeclass.entity.Pessoa;
import br.com.timeclass.timeclass.repository.PessoaRepository;

@Service
public class PessoaService {
    @Autowired
    private PessoaRepository pessoaRepository;
    
    // Método para salvar um Pessoa
    public Pessoa save(Pessoa pessoa) {
        return pessoaRepository.save(pessoa);
    }

    // Método para listar todos os Pessoa
    public List<Pessoa> findAll() {
        return pessoaRepository.findAll();
    }

    //Método para excluir um Pessoa pelo id
    public void deleteById(Integer id){
        pessoaRepository.deleteById(id);
    }

    //Método para buscar o Pessoa pelo id
    public Pessoa findById(Integer id){
        return pessoaRepository.findById(id).orElse(null);
}
}
