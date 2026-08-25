package br.com.timeclass.timeclass.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.timeclass.timeclass.entity.Agendamento;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Integer> {
    
}
