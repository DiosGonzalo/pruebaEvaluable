package com.salesianostriana.dam.pruebaevaluable.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Museo {

    @Id
    @GeneratedValue
    private Long id;
    private String nombre;
    private String ciudad;
    private String anioApertura;
    private int numSalas;
    private String descripcion;
    private String url;

}
