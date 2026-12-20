package com.olga.reserglow.repositorio;

import com.olga.reserglow.entidad.Servicios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServicioRepositorio  extends JpaRepository<Servicios, Integer> {
    @Query(value = "SELECT * FROM servicios", nativeQuery = true)
    List<Servicios> obtenerServicios();
}

