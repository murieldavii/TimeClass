package br.com.timeclass.timeclass.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.timeclass.timeclass.entity.Turma;
import br.com.timeclass.timeclass.repository.TurmaRepository;

@Service
public class TurmaService {
    @Autowired
    private TurmaRepository turmaRepository;
     

    // Método para salvar um turma
    public Turma save(Turma turma) {
        return turmaRepository.save(turma);
    }

    // Método para listar todos os turmas
    public List<Turma> findAll() {
        return turmaRepository.findAll();
    }

    //Método para excluir um turma pelo id
    public void deleteById(Integer id){
        turmaRepository.deleteById(id);
    }

    //Método para buscar o turma pelo id
    public Turma findById(Integer id){
        return turmaRepository.findById(id).orElse(null);
    }
}
