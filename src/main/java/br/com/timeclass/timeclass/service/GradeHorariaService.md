package br.com.projetotcc.projetotcc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.projetotcc.projetotcc.entity.GradeHoraria;
import br.com.projetotcc.projetotcc.repository.GradeHorariaRepository;

@Service
public class GradeHorariaService {
    @Autowired
private GradeHorariaRepository gradeHorariaRepository;


       // Método para salvar um gradehoraria
    public GradeHoraria save(GradeHoraria gradehoraria) {
        return gradeHorariaRepository.save(gradehoraria);
    }

    // Método para listar todos os GradeHoraria
    public List<GradeHoraria> findAll() {
        return gradeHorariaRepository.findAll();
    }

    //Método para excluir um gradehoraria pelo id
    public void deleteById(Integer id){
        gradeHorariaRepository.deleteById(id);
    }

    //Método para buscar o gradehoraria pelo id
    public GradeHoraria findById(Integer id){
        return gradeHorariaRepository.findById(id).orElse(null);
    }

}
