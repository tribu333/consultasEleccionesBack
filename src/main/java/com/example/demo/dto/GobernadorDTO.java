package com.example.demo.dto;

public class GobernadorDTO {
        private String nombresApellidos;
        private String partido;
        private String departamento;
        
        // Constructores, getters y setters
        public GobernadorDTO(String nombresApellidos, String partido, String departamento) {
            this.nombresApellidos = nombresApellidos;
            this.partido = partido;
            this.departamento = departamento;
        }
        
        public String getNombresApellidos() { return nombresApellidos; }
        public void setNombresApellidos(String nombresApellidos) { this.nombresApellidos = nombresApellidos; }
        
        public String getPartido() { return partido; }
        public void setPartido(String partido) { this.partido = partido; }
        
        public String getDepartamento() { return departamento; }
        public void setDepartamento(String departamento) { this.departamento = departamento; }
    }