package com.example.demo.dto;

import lombok.Data;
import java.util.Map;

@Data
public class EstadisticaAlcaldesDTO {
    private Integer totalAlcaldes;
    private Map<String, Long> alcaldesPorDepartamento;
    private Map<String, Long> alcaldesPorPartido;
}