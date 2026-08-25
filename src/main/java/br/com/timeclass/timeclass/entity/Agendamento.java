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
public class Agendamento {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idAgendamento;
    private String diaSemana;
    private String horaInicio;
    private String horaFim;
    private String status;
    private String data;

     @ManyToOne
    @JoinColumn(name = "idlaboratorio_fk")
    private Laboratorio laboratorio;
}
