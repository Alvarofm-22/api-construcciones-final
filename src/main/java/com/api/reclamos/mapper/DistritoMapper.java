package com.api.reclamos.mapper;

import com.api.reclamos.DTO.DistritoDTO;
import com.api.reclamos.DTO.DistritoResponseDTO;
import com.api.reclamos.models.Distrito;

public class DistritoMapper {


    public static DistritoDTO toComboDTO(Distrito d){
        return new DistritoDTO(d.getId(), d.getNombre());
    }

    public static DistritoResponseDTO toDTO(Distrito d){
        return new DistritoResponseDTO(
                d.getId(),
                d.getNombre(),
                d.getIsActive()
        );
    }

}
