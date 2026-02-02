package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.model.CandidatoElectoral;
import com.example.demo.repository.CandidatoElectoralRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;  // ← AÑADE ESTE IMPORT
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CandidatoElectoralService {
    
    @Autowired
    private CandidatoElectoralRepository candidatoElectoralRepository;
    
    // 1. Método NUEVO: Obtener partidos con alcaldes por municipio
    public MunicipioPartidosAlcaldesDTO obtenerPartidosConAlcaldesPorMunicipio(String municipio) {
        List<Object[]> resultados = candidatoElectoralRepository.findPartidosConAlcaldesByMunicipio(municipio);
        String res = candidatoElectoralRepository.findProvinciaByMunicipio(municipio);
        List<PartidoAlcaldeDTO> partidosConAlcaldes = new ArrayList<>();
        
        for (Object[] resultado : resultados) {
            String partido = (String) resultado[0];
            String alcalde = (String) resultado[1];
            String estado = (String) resultado[2];
            
            partidosConAlcaldes.add(new PartidoAlcaldeDTO(partido, alcalde, estado));
        }
        
        return new MunicipioPartidosAlcaldesDTO(municipio, partidosConAlcaldes, res);
    }
    // 1. Obtener partidos por municipio
    /* public MunicipioPartidosDTO obtenerPartidosPorMunicipio(String municipio) {
        List<String> partidos = candidatoElectoralRepository.findPartidosByMunicipio(municipio);

        return new MunicipioPartidosDTO(municipio, partidos);
    } */
    
    // 2. Obtener gobernadores y sus partidos
    public List<GobernadorDTO> obtenerGobernadores() {
        List<Object[]> results = candidatoElectoralRepository.findGobernadoresConPartidos();
        
        return results.stream()
            .map(obj -> new GobernadorDTO(
                (String) obj[0],  // nombresApellidos
                (String) obj[1],  // partido
                ""                // departamento (si lo necesitas)
            ))
            .collect(Collectors.toList());
    }
    
    // 3. Búsqueda en tiempo real por nombre
    public List<BusquedaDTO> buscarPorNombre(String nombre) {
        List<Object[]> results = candidatoElectoralRepository.buscarPorNombre(nombre);
        
        return results.stream()
            .map(obj -> new BusquedaDTO(
                (String) obj[4],  // nombresApellidos
                (String) obj[0],  // partido
                (String) obj[1],  // departamento
                (String) obj[2],  // provincia
                (String) obj[3],   // municipio
                (String) obj[5],    //candidato
                (String) obj[6]     //estado habilidato,inhabilitado
            ))
            .collect(Collectors.toList());
    }
    
    // Métodos adicionales
    public List<CandidatoElectoral> findByMunicipio(String municipio) {
        return candidatoElectoralRepository.findByMunicipioAndEstado(municipio, "ACTIVO");
    }
    
    public List<CandidatoElectoral> findByTipoCandidato(String tipoCandidato) {
        return candidatoElectoralRepository.findByCandidatoAndEstado(tipoCandidato, "ACTIVO");
    }

    // Método para obtener alcaldes por municipio
    public List<AlcaldeDTO> obtenerAlcaldesPorMunicipio(String municipio) {
        //log.info("Buscando alcaldes para municipio: '{}'", municipio);
        
        // Primero intenta con la consulta exacta
        List<Object[]> resultados = candidatoElectoralRepository.findAlcaldesByMunicipio(municipio);
        
        // Si no encuentra resultados, usa la versión flexible
        if (resultados.isEmpty()) {
            //log.info("No se encontraron alcaldes con búsqueda exacta, intentando flexible...");
            resultados = candidatoElectoralRepository.findAlcaldesByMunicipioFlexible(municipio);
        }
        
        //log.info("Encontrados {} alcaldes para municipio '{}'", resultados.size(), municipio);
        
        return resultados.stream()
                .map(result -> new AlcaldeDTO(
                    (String) result[0],  // nombresApellidos
                    (String) result[1],  // partido
                    (String) result[2]   // departamento
                ))
                .collect(Collectors.toList());
    }
    
    // Método para obtener todos los alcaldes
    public List<AlcaldeDTO> obtenerTodosAlcaldes() {
        //log.info("Buscando todos los alcaldes...");
        
        List<Object[]> resultados = candidatoElectoralRepository.findAllAlcaldes();
        //log.info("Encontrados {} alcaldes en total", resultados.size());
        
        return resultados.stream()
                .map(result -> new AlcaldeDTO(
                    (String) result[0],  // nombresApellidos
                    (String) result[1],  // partido
                    (String) result[2],  // departamento
                    result[3] != null ? (String) result[3] : ""  // municipio
                ))
                .collect(Collectors.toList());
    }
    
    // Método para estadísticas de alcaldes
    public EstadisticaAlcaldesDTO obtenerEstadisticasAlcaldes() {
        List<AlcaldeDTO> todosAlcaldes = obtenerTodosAlcaldes();
        
        EstadisticaAlcaldesDTO estadisticas = new EstadisticaAlcaldesDTO();
        estadisticas.setTotalAlcaldes(todosAlcaldes.size());
        
        // Contar por departamento
        estadisticas.setAlcaldesPorDepartamento(
            todosAlcaldes.stream()
                .collect(Collectors.groupingBy(
                    AlcaldeDTO::getDepartamento,
                    Collectors.counting()
                ))
        );
        
        // Contar por partido
        estadisticas.setAlcaldesPorPartido(
            todosAlcaldes.stream()
                .collect(Collectors.groupingBy(
                    AlcaldeDTO::getPartido,
                    Collectors.counting()
                ))
        );
        
        return estadisticas;
    }
}