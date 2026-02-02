package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.service.CandidatoElectoralService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/candidatos")
@CrossOrigin(origins = "*") // Para desarrollo, configura CORS apropiadamente en producción
@Tag(name = "Gestion de Asistencia", description = "Operaciones de asistencias")
public class CandidatoElectoralController {
    
    @Autowired
    private CandidatoElectoralService candidatoElectoralService;

    @Operation(
        summary = "Obtener partidos con alcaldes",
        description = "partidos de municipio. Que partidos participan en un municipio?"
    )
    @GetMapping("/municipio/{municipio}/partidos-con-alcaldes")
    public ResponseEntity<MunicipioPartidosAlcaldesDTO> getPartidosConAlcaldesByMunicipio(
            @PathVariable String municipio) {
        
        MunicipioPartidosAlcaldesDTO resultado = 
            candidatoElectoralService.obtenerPartidosConAlcaldesPorMunicipio(municipio);
        
        return ResponseEntity.ok(resultado);
    }
    /* @Operation(
        summary = "Obtener partidos",
        description = "partidos de municipio. Que partidos participan en un municipio?"
    ) */
    /* // 1. Endpoint para obtener partidos por municipio
    @GetMapping("/municipio/{municipio}/partidos")
    public ResponseEntity<MunicipioPartidosDTO> getPartidosByMunicipio(
            @PathVariable String municipio) {
        MunicipioPartidosDTO partidos = candidatoElectoralService.obtenerPartidosPorMunicipio(municipio);
        return ResponseEntity.ok(partidos);
    } */
    
    @Operation(
        summary = "Gobernadors",
        description = "Que gobernadores participan?"
    )
    // 2. Endpoint para obtener gobernadores
    @GetMapping("/gobernadores")
    public ResponseEntity<List<GobernadorDTO>> getGobernadores() {
        List<GobernadorDTO> gobernadores = candidatoElectoralService.obtenerGobernadores();
        return ResponseEntity.ok(gobernadores);
    }
    
    @Operation(
        summary = "busqueda de candidato",
        description = "partido, departamento, provincia, municipio"
    )
    // 3. Endpoint para búsqueda en tiempo real
    @GetMapping("/buscar")
    public ResponseEntity<List<BusquedaDTO>> buscarPorNombre(
            @RequestParam("nombre") String nombre) {
        List<BusquedaDTO> resultados = candidatoElectoralService.buscarPorNombre(nombre);
        return ResponseEntity.ok(resultados);
    }
    
    // Endpoint alternativo con paginación para búsqueda
    @Hidden
    @GetMapping("/buscar-avanzado")
    public ResponseEntity<List<BusquedaDTO>> buscarAvanzado(
            @RequestParam("nombre") String nombre,
            @RequestParam(value = "departamento", required = false) String departamento,
            @RequestParam(value = "municipio", required = false) String municipio) {
        // Implementación con filtros adicionales si es necesario
        List<BusquedaDTO> resultados = candidatoElectoralService.buscarPorNombre(nombre);
        return ResponseEntity.ok(resultados);
    }

    // 8. NUEVO ENDPOINT: Alcaldes por municipio
    @GetMapping("/municipio/alcaldes")
    public ResponseEntity<List<AlcaldeDTO>> getAlcaldesByMunicipio(
            /* @PathVariable String municipio */) {
        
        List<AlcaldeDTO> alcaldes = candidatoElectoralService.obtenerAlcaldesPorMunicipio("cochabamba");
        
        if (alcaldes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(alcaldes);
    }
    
    @Hidden
    // 9. Endpoint: Todos los alcaldes
    @GetMapping("/all/alcaldes")
    public ResponseEntity<List<AlcaldeDTO>> getAllAlcaldes() {
        List<AlcaldeDTO> alcaldes = candidatoElectoralService.obtenerTodosAlcaldes();
        
        if (alcaldes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(alcaldes);
    }
    @Hidden
    // 10. Endpoint: Estadísticas de alcaldes
    @GetMapping("/alcaldes/estadisticas")
    public ResponseEntity<EstadisticaAlcaldesDTO> getEstadisticasAlcaldes() {
        EstadisticaAlcaldesDTO estadisticas = candidatoElectoralService.obtenerEstadisticasAlcaldes();
        return ResponseEntity.ok(estadisticas);
    }
    /* @Hidden
    // 11. Endpoint combinado: Municipio con partidos y alcaldes
    @GetMapping("/municipio/{municipio}/completo")
    public ResponseEntity<MunicipioCompletoDTO> getMunicipioCompleto(
            @PathVariable String municipio) {
        
        // Obtener partidos
        MunicipioPartidosDTO partidos = candidatoElectoralService.obtenerPartidosPorMunicipio(municipio);
        
        // Obtener alcaldes
        List<AlcaldeDTO> alcaldes = candidatoElectoralService.obtenerAlcaldesPorMunicipio(municipio);
        
        MunicipioCompletoDTO completo = new MunicipioCompletoDTO();
        completo.setMunicipio(municipio);
        completo.setPartidos(partidos);
        completo.setAlcaldes(alcaldes);
        completo.setTotalAlcaldes(alcaldes.size());
        
        return ResponseEntity.ok(completo);
    } */
}
