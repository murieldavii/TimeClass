package br.com.timeclass.timeclass.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.timeclass.timeclass.entity.Professor;

public interface ProfessorRepository extends JpaRepository<Professor, Integer> {

  
}
