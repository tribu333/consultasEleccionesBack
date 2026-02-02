package com.example.demo.dto;

    public class BusquedaDTO {
        private String nombresApellidos;
        private String partido;
        private String departamento;
        private String provincia;
        private String municipio;
        private String cargoPostulacion;
        private String estado;
        
        // Constructores, getters y setters
        public BusquedaDTO(String nombresApellidos, String partido, String departamento, 
                           String provincia, String municipio, String cargoPostulacion, String estado) {
            this.nombresApellidos = nombresApellidos;
            this.partido = partido;
            this.departamento = departamento;
            this.provincia = provincia;
            this.municipio = municipio;
            this.cargoPostulacion = cargoPostulacion;
            this.estado = estado;
        }
        
        // Getters y Setters
        public String getNombresApellidos() { return nombresApellidos; }
        public void setNombresApellidos(String nombresApellidos) { this.nombresApellidos = nombresApellidos; }
        
        public String getPartido() { return partido; }
        public void setPartido(String partido) { this.partido = partido; }
        
        public String getDepartamento() { return departamento; }
        public void setDepartamento(String departamento) { this.departamento = departamento; }
        
        public String getProvincia() { return provincia; }
        public void setProvincia(String provincia) { this.provincia = provincia; }
        
        public String getMunicipio() { return municipio; }
        public void setMunicipio(String municipio) { this.municipio = municipio; }

        public String getCargoPostulacion(){ return cargoPostulacion;}
        public void setCargoPostulacion(String cargoPostulacion){ this.cargoPostulacion = cargoPostulacion;}

        public String getEstado(){ return estado;}
        public void setEstado(String estado){ this.estado=estado;}

/*         public String getCandidato(){ return estado;}
        public void setCandidato(String candidato){ this.candidato=candidato;} */
}
