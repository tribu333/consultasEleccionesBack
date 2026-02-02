// CandidatoElectoral.java
package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "candidatos_electorales")
public class CandidatoElectoral {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "partido", nullable = false)
    private String partido;
    
    @Column(name = "departamento")
    private String departamento;
    
    @Column(name = "provincia")
    private String provincia;
    
    @Column(name = "municipio")
    private String municipio;
    
    @Column(name = "candidato")
    private String candidato;
    
    @Column(name = "posicion")
    private Integer posicion;
    
    @Column(name = "titularidad")
    private String titularidad;
    
    @Column(name = "nombres_apellidos")
    private String nombresApellidos;
    
    @Column(name = "documento")
    private String documento;
    
    @Column(name = "genero")
    private String genero;
    
    @Column(name = "edad")
    private Integer edad;
    
    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;
    
    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;
    
    @Column(name = "requisito")
    private String requisito;
    
    @Column(name = "estado")
    private String estado;
    
    // Constructores
    public CandidatoElectoral() {}
    
    public CandidatoElectoral(String partido, String municipio, String candidato, 
                             String nombresApellidos, String estado) {
        this.partido = partido;
        this.municipio = municipio;
        this.candidato = candidato;
        this.nombresApellidos = nombresApellidos;
        this.estado = estado;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getPartido() { return partido; }
    public void setPartido(String partido) { this.partido = partido; }
    
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
    
    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }
    
    public String getMunicipio() { return municipio; }
    public void setMunicipio(String municipio) { this.municipio = municipio; }
    
    public String getCandidato() { return candidato; }
    public void setCandidato(String candidato) { this.candidato = candidato; }
    
    public Integer getPosicion() { return posicion; }
    public void setPosicion(Integer posicion) { this.posicion = posicion; }
    
    public String getTitularidad() { return titularidad; }
    public void setTitularidad(String titularidad) { this.titularidad = titularidad; }
    
    public String getNombresApellidos() { return nombresApellidos; }
    public void setNombresApellidos(String nombresApellidos) { this.nombresApellidos = nombresApellidos; }
    
    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }
    
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    
    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }
    
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    
    public String getRequisito() { return requisito; }
    public void setRequisito(String requisito) { this.requisito = requisito; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}