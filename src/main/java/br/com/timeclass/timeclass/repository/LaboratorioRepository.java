package br.com.timeclass.timeclass.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import br.com.timeclass.timeclass.entity.Laboratorio;

public interface LaboratorioRepository extends JpaRepository<Laboratorio, Integer> {

    
}
