package br.com.timeclass.timeclass.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Coordenacao extends Pessoa{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String cargo;

  
}
