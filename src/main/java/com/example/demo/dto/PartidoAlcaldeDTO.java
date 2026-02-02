package com.example.demo.dto;

public class PartidoAlcaldeDTO {
    private String partido;
    private String alcalde;
    private String estadoAlcalde; // "HABILITADO" o "INHABILITADO"
    
    // Constructores
    public PartidoAlcaldeDTO() {}
    
    public PartidoAlcaldeDTO(String partido, String alcalde, String estadoAlcalde) {
        this.partido = partido;
        this.alcalde = alcalde;
        this.estadoAlcalde = estadoAlcalde;
    }
    
    // Getters y Setters
    public String getPartido() { return partido; }
    public void setPartido(String partido) { this.partido = partido; }
    
    public String getAlcalde() { return alcalde; }
    public void setAlcalde(String alcalde) { this.alcalde = alcalde; }
    
    public String getEstadoAlcalde() { return estadoAlcalde; }
    public void setEstadoAlcalde(String estadoAlcalde) { this.estadoAlcalde = estadoAlcalde; }
}