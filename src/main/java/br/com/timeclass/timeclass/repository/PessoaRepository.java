package br.com.timeclass.timeclass.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import br.com.timeclass.timeclass.entity.Pessoa;


public interface PessoaRepository extends JpaRepository<Pessoa, Integer>{

    
}
