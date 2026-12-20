package com.olga.reserglow.repositorio;

import com.olga.reserglow.entidad.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpresaRepositorio extends JpaRepository<Empresa, Integer> {
    static List<Empresa> obtenerEmpresas(String nombreServicio) {
        return List.of();
    }

    boolean existsByNombreAndCorreo(String nombre, String correo);

    boolean existsByCorreoAndContrasenaHash(String correo, String contrasenaHash);
}
