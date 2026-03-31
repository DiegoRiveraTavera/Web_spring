package com.example.demo.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.ToString;

@Data
@Entity
@Table(name = "divisiones") //es para ponerle nombre a la tabla sino crea la tabla con el nombre de la clase
public class Division {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotEmpty
   //@Column(min=3, max=5) //para que solo se puedan meter datos de 3 a 5 caracteres
    private String clave;

    @NotEmpty
    private String nombre;

    private boolean activo;

    @ToString.Exclude
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "division")
    private List<OfertaEducativa> programasEducativos; 

}
