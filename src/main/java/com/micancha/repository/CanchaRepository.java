package com.micancha.repository;

import com.micancha.entity.CanchaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface CanchaRepository extends JpaRepository<CanchaEntity, Long> {

    @org.springframework.data.jpa.repository.Lock(jakarta.persistence.LockModeType.PESSIMISTIC_WRITE)
    @org.springframework.data.jpa.repository.Query("select c from CanchaEntity c where c.id = :id")
    java.util.Optional<CanchaEntity> bloquear(@org.springframework.data.repository.query.Param("id") Long id);

    // Buscar canchas por estado
    List<CanchaEntity> findByEstado(String estado);
    // Buscar por nombre
    List<CanchaEntity> findByNombreContainingIgnoreCase(String nombre);
    // Buscar por ciudad
    List<CanchaEntity> findByCiudad(String ciudad);
    // Buscar por categoría
    List<CanchaEntity> findByCategoria(String categoria);
    // Buscar por país
    List<CanchaEntity> findByPais(String pais);
    // Buscar por ciudad y categoría
    List<CanchaEntity> findByCiudadAndCategoria(String ciudad, String categoria);
    // Buscar por precio máximo
    List<CanchaEntity> findByPrecioHoraLessThanEqual(BigDecimal precio);
}
