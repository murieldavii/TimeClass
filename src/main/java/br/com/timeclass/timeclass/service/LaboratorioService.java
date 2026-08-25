package br.com.timeclass.timeclass.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.timeclass.timeclass.entity.Laboratorio;
import br.com.timeclass.timeclass.repository.LaboratorioRepository;

@Service
public class LaboratorioService {
    @Autowired
    private LaboratorioRepository laboratorioRepository;

       // Método para salvar um laboratorio
    public Laboratorio save(Laboratorio laboratorio) {
        return laboratorioRepository.save(laboratorio);
    }

    // Método para listar todos os Laboratorio
    public List<Laboratorio> findAll() {
        return laboratorioRepository.findAll();
    }

    //Método para excluir um laboratorio pelo id
    public void deleteById(Integer id){
        laboratorioRepository.deleteById(id);
    }

    //Método para buscar o laboratorio pelo id
    public Laboratorio findById(Integer id){
        return laboratorioRepository.findById(id).orElse(null);
    }
}
