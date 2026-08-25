package br.com.timeclass.timeclass.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.timeclass.timeclass.entity.Coordenacao;

public interface CoordenacaoRepository extends JpaRepository<Coordenacao, Integer> {

    
}
