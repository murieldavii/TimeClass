package br.com.timeclass.timeclass.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Professor extends Pessoa{
 
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String cargaHoraria;

     @ManyToOne
    @JoinColumn(name = "idDisponibilidade_fk")
    private Disponibilidade disponibilidade;
}
