package br.com.projetotcc.projetotcc.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Coordenacao extends Pessoa{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String cargo;

    
}
