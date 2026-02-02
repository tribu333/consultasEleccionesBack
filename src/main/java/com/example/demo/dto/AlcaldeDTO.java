package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlcaldeDTO {
    private String nombresApellidos;
    private String partido;
    private String departamento;
    private String municipio; // Opcional, para cuando se quiera mostrar
    
    // Constructor para cuando NO se incluye municipio
    public AlcaldeDTO(String nombresApellidos, String partido, String departamento) {
        this.nombresApellidos = nombresApellidos;
        this.partido = partido;
        this.departamento = departamento;
        this.municipio = "";
    }
}