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
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idTurma;
    private String nome;
    private String curso;
    private String modulo;
    private String periodo;

    @ManyToOne
    @JoinColumn(name = "idProfessor_fk")
    private Professor professor;
}