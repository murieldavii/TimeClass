package br.com.timeclass.timeclass.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Disponibilidade {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idDisponibilidade;
    private String diaSemana;
    private String horarioInicio;
    private String horarioFim;
    private Boolean status;

     @ManyToOne
    @JoinColumn(name = "idProfessor_fk")
    private Professor professor;


}