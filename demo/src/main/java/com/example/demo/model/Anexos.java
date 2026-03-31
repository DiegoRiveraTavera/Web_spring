package com.example.demo.model;

import lombok.NoArgsConstructor;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Anexos {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;

@Column(length = 300)
@NotEmpty
private String mision;

@Column(length = 300)
@NotEmpty
private String vision;

@Column(length = 300)
@NotEmpty
private String politica;

@Column(length = 300)
@NotEmpty
private String objetivos;

@Column(length = 300)
@NotEmpty
private String valores;

}
