package com.olga.reserglow.repositorio;

import com.olga.reserglow.entidad.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepositorio extends JpaRepository<Cliente, Integer> {
    boolean existsByCorreo(String correo);

    boolean existsByCorreoAndContrasenaHash(String correo, String contrasenaHash);
}
