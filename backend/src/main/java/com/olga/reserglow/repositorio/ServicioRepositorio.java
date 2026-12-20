package com.olga.reserglow.repositorio;

import com.olga.reserglow.entidad.Servicios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicioRepositorio  extends JpaRepository<Servicios, Integer> {
}

