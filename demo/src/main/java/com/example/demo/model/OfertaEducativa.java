package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.ToString;

@Data
@Entity
public class OfertaEducativa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //IDENTITY es para que en la base de datos sea autoincrementable
    private int id; 

    @NotEmpty
    private String nombreOferta;
    
    private String modalidad;

    @NotEmpty
    @Size(min=2, max=100)
    private String imagen;

    @ToString.Exclude
    @ManyToOne
    @JoinColumn(name = "id_division")
    private Division division;
    //private PerfilDeIngreso perfilDeIngreso;
    
}
