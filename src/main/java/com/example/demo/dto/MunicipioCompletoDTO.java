package com.example.demo.dto;

import lombok.Data;
import java.util.List;

@Data
public class MunicipioCompletoDTO {
    private String municipio;
    private MunicipioPartidosDTO partidos;
    private List<AlcaldeDTO> alcaldes;
    private Integer totalAlcaldes;
}