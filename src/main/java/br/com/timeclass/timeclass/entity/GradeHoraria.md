package br.com.projetotcc.projetotcc.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class GradeHoraria {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idGradeHoraria;
    private String diaSemana;
    private String horarioInicio;
    private String horarioFim;

    @ManyToOne
    @JoinColumn(name = "id_fk")
    private Agendamento agendamento;
}