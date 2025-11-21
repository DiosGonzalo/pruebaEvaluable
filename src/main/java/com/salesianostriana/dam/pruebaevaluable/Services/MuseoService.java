package com.salesianostriana.dam.pruebaevaluable.Services;

import com.salesianostriana.dam.pruebaevaluable.Repository.MuseoRepository;
import com.salesianostriana.dam.pruebaevaluable.model.Dto.MuseoResponseDto;
import com.salesianostriana.dam.pruebaevaluable.model.Museo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MuseoService {
    private MuseoRepository museoRepository;

    public List<Museo> getAll(){
        return museoRepository.findAll();
    }

    public MuseoResponseDto findById(Long id){
        return museoRepository.findById(id).orElse(null);
    }
    public void edit(Long id, MuseoResponseDto museoResponseDto){
        MuseoResponseDto museo = findById(id);

        museo(
                museo.nombre(museoResponseDto.nombre()),
                museo.(museoResponseDto)

        )
    }

    public void delete(Long id){
        museoRepository.delete(findById(id));
    }

}
