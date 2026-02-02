package com.example.demo.repository;


import com.example.demo.model.CandidatoElectoral;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidatoElectoralRepository extends JpaRepository<CandidatoElectoral, Long> {
    // CONSULTA SIMPLE: Partidos con su alcalde para un municipio
    @Query("SELECT DISTINCT c.partido, c.nombresApellidos, c.estado, c.provincia " +
           "FROM CandidatoElectoral c " +
           "WHERE UPPER(c.municipio) = UPPER(:municipio) " +
           "AND UPPER(c.candidato) LIKE '%ALCALDE%' " +
           "ORDER BY c.partido")
    List<Object[]> findPartidosConAlcaldesByMunicipio(@Param("municipio") String municipio);
    
    @Query("SELECT DISTINCT c.provincia FROM CandidatoElectoral c " +
           "WHERE UPPER(c.municipio) = UPPER(:municipio) " +
           "AND c.provincia IS NOT NULL " +
           "LIMIT 1")
    String findProvinciaByMunicipio(@Param("municipio") String municipio);

    // 1. Obtener partidos únicos por municipio (activos)
    @Query("SELECT DISTINCT c.partido FROM CandidatoElectoral c " +
           "WHERE UPPER(c.municipio) = UPPER(:municipio) " +
           "ORDER BY c.partido")
    List<String> findPartidosByMunicipio(@Param("municipio") String municipio);
    
    // 1b. Versión con LIKE para búsqueda flexible
    /* @Query("SELECT DISTINCT c.partido FROM CandidatoElectoral c " +
           "WHERE UPPER(c.municipio) LIKE UPPER(CONCAT('%', :municipio, '%')) " +
           "AND c.estado = 'ACTIVO' " +
           "ORDER BY c.partido")
    List<String> findPartidosByMunicipioContaining(@Param("municipio") String municipio); */
    
    // 2. Obtener gobernadores y sus partidos con departamento
    @Query("SELECT c.nombresApellidos, c.partido FROM CandidatoElectoral c " +
           "WHERE (c.candidato LIKE '%Gobernador%' OR " +
           "       c.candidato LIKE '%gobernador%' OR " +
           "       c.candidato LIKE '%GUBERNADOR%' OR " +
           "       c.candidato = 'Gobernador')")
    List<Object[]> findGobernadoresConPartidos();
    
    // 2b. Versión específica por departamento
    @Query("SELECT c.nombresApellidos, c.partido, c.departamento " +
           "FROM CandidatoElectoral c " +
           "WHERE UPPER(c.candidato) = 'GOBERNADOR' " +
           "AND UPPER(c.departamento) = UPPER(:departamento) " +
           "AND c.estado = 'ACTIVO'")
    List<Object[]> findGobernadoresByDepartamento(@Param("departamento") String departamento);
    
    // 3. Búsqueda en tiempo real por nombre
    @Query("SELECT c.partido, c.departamento, c.provincia, c.municipio, c.nombresApellidos, c.candidato, c.estado " +
           "FROM CandidatoElectoral c " +
           "WHERE UPPER(c.nombresApellidos) LIKE UPPER(CONCAT('%', :nombre, '%')) " +
           "ORDER BY c.nombresApellidos, c.departamento, c.municipio")
    List<Object[]> buscarPorNombre(@Param("nombre") String nombre);
    
    // 3b. Búsqueda avanzada con múltiples criterios
    @Query("SELECT c.partido, c.departamento, c.provincia, c.municipio, c.nombresApellidos, c.estado " +
           "FROM CandidatoElectoral c " +
           "WHERE (:nombre IS NULL OR UPPER(c.nombresApellidos) LIKE UPPER(CONCAT('%', :nombre, '%'))) " +
           "AND (:departamento IS NULL OR UPPER(c.departamento) = UPPER(:departamento)) " +
           "AND (:municipio IS NULL OR UPPER(c.municipio) = UPPER(:municipio)) ")
    List<Object[]> buscarAvanzado(@Param("nombre") String nombre,
                                  @Param("departamento") String departamento,
                                  @Param("municipio") String municipio);
    
    // Consultas derivadas
    List<CandidatoElectoral> findByMunicipioAndEstado(String municipio, String estado);
    
    List<CandidatoElectoral> findByCandidatoAndEstado(String candidato, String estado);
    
    List<CandidatoElectoral> findByNombresApellidosContainingIgnoreCaseAndEstado(
        String nombresApellidos, String estado);
    
    List<CandidatoElectoral> findByPartidoAndEstado(String partido, String estado);
    
    // Conteo de candidatos por partido en un municipio
    @Query("SELECT c.partido, COUNT(c) FROM CandidatoElectoral c " +
           "WHERE UPPER(c.municipio) = UPPER(:municipio) " +
           "GROUP BY c.partido " +
           "ORDER BY COUNT(c) DESC")
    List<Object[]> countCandidatosByPartidoInMunicipio(@Param("municipio") String municipio);

    // 6. NUEVA CONSULTA: Alcaldes por municipio
    @Query("SELECT c.nombresApellidos, c.partido, c.departamento " +
           "FROM CandidatoElectoral c " +
           "WHERE (c.candidato LIKE '%Alcalde%' OR " +
           "       c.candidato LIKE '%alcalde%' OR " +
           "       c.candidato = 'Alcalde') " +
           "AND c.municipio = :municipio " +
           "ORDER BY c.nombresApellidos")
    List<Object[]> findAlcaldesByMunicipio(@Param("municipio") String municipio);
    
    // 7. Versión alternativa más flexible (por si hay variaciones)
    @Query("SELECT c.nombresApellidos, c.partido, c.departamento " +
           "FROM CandidatoElectoral c " +
           "WHERE UPPER(c.candidato) LIKE '%ALCALDE%' " +
           "AND UPPER(c.municipio) LIKE UPPER(CONCAT('%', :municipio, '%')) " +
           "ORDER BY c.nombresApellidos")
    List<Object[]> findAlcaldesByMunicipioFlexible(@Param("municipio") String municipio);
    
    // 8. Para obtener todos los alcaldes (sin filtrar por municipio)
    @Query("SELECT c.nombresApellidos, c.partido, c.departamento, c.municipio " +
           "FROM CandidatoElectoral c " +
           "WHERE UPPER(c.candidato) LIKE '%ALCALDE%' " +
           "ORDER BY c.municipio, c.nombresApellidos")
    List<Object[]> findAllAlcaldes();
}