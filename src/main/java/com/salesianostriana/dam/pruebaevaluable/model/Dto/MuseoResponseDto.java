package com.salesianostriana.dam.pruebaevaluable.model.Dto;

import com.salesianostriana.dam.pruebaevaluable.model.Museo;

public record MuseoResponseDto (
        Long id,
        String nombre,
        String ciudad,
        String anioApertura,
        int numSalas,
        String descripcion,
        String url


) {
    public MuseoResponseDto toEntity(MuseoDto museoDto){
        return new MuseoResponseDto(
                this.nombre(museoDto.nombre),

        )

    }
}
