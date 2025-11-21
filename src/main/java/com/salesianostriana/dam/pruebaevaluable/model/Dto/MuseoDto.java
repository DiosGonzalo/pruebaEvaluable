package com.salesianostriana.dam.pruebaevaluable.model.Dto;

import com.salesianostriana.dam.pruebaevaluable.model.Museo;
import lombok.Data;


public record MuseoDto(
         Long id,
         String nombre,
         String ciudad,
         String anioApertura,
         int numSalas,
         String descripcion,
         String url

) {
    public Museo toEntity(MuseoDto dto){
        return new Museo(
                nombre = (dto.nombre()),

        )
    }
}
