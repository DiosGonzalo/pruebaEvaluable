package com.salesianostriana.dam.pruebaevaluable.controllers;

import com.salesianostriana.dam.pruebaevaluable.Services.MuseoService;
import com.salesianostriana.dam.pruebaevaluable.model.Dto.MuseoDto;
import com.salesianostriana.dam.pruebaevaluable.model.Dto.MuseoResponseDto;
import com.salesianostriana.dam.pruebaevaluable.model.Museo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/museum/")
@Tag(name = "Api Museos", description = "Api para manejar museos" )
public class MuseoController {
    MuseoService museoService;

    @GetMapping
    @Operation
    @ApiResponses({
            ApiResponse{

    }
    }
    )
    public List<Museo> getAll(){
        return museoService.getAll();
    }


    @GetMapping (/{id})
    @Operation
    @ApiResponses({
            ApiResponse{

    }
    }
    )
    public MuseoDto buscarPorId(Long id){
        return museoService.findById(id);
    }

    @PostMapping (/edit/{id})
    public void delete(Long id, Museo museo){
        return museoService.edit(id, museo);
    }

    @DeleteMapping (/delete)
    public void delete(Long id){
    museoService.delete(id);
    }


}
