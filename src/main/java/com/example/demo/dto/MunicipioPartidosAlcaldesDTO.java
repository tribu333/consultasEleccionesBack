package com.example.demo.dto;

import java.util.List;

public class MunicipioPartidosAlcaldesDTO {
    private String municipio;
    private String provincia;
    private List<PartidoAlcaldeDTO> partidosConAlcaldes;
    private int totalPartidos;
    
    // Constructores
    public MunicipioPartidosAlcaldesDTO() {}
    
    public MunicipioPartidosAlcaldesDTO(String municipio, List<PartidoAlcaldeDTO> partidosConAlcaldes, String provincia) {
        this.municipio = municipio;
        this.partidosConAlcaldes = partidosConAlcaldes;
        this.totalPartidos = partidosConAlcaldes != null ? partidosConAlcaldes.size() : 0;
        this.provincia = provincia;
    }
    
    // Getters y Setters
    public String getMunicipio() { return municipio; }
    public void setMunicipio(String municipio) { this.municipio = municipio; }
    
    public List<PartidoAlcaldeDTO> getPartidosConAlcaldes() { return partidosConAlcaldes; }
    public void setPartidosConAlcaldes(List<PartidoAlcaldeDTO> partidosConAlcaldes) {
        this.partidosConAlcaldes = partidosConAlcaldes;
        this.totalPartidos = partidosConAlcaldes != null ? partidosConAlcaldes.size() : 0;
    }
    
    public int getTotalPartidos() { return totalPartidos; }
    public void setTotalPartidos(int totalPartidos) { this.totalPartidos = totalPartidos; }

    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }
}