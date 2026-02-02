package com.example.demo.dto;

import java.util.List;

public class MunicipioPartidosDTO {
    private String municipio;
        private List<String> partidos;
        
        
        // Constructores, getters y setters
        public MunicipioPartidosDTO(String municipio, List<String> partidos) {
            this.municipio = municipio;
            this.partidos = partidos;
        }
        
        public String getMunicipio() { return municipio; }
        public void setMunicipio(String municipio) { this.municipio = municipio; }
        
        public List<String> getPartidos() { return partidos; }
        public void setPartidos(List<String> partidos) { this.partidos = partidos; }
    }

