package com.olga.reserglow.servicio;

import com.olga.reserglow.entidad.Empresa;
import com.olga.reserglow.repositorio.ClienteRepositorio;
import com.olga.reserglow.repositorio.EmpresaRepositorio;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
@Service
public class EmpresaServicio {

    private final EmpresaRepositorio empresaRepositorio;

    public EmpresaServicio(EmpresaRepositorio empresaRepositorio) {
        this.empresaRepositorio = empresaRepositorio;
    }

    public boolean guardarEmpresa( String correo, String contrasena, String nombre, String ciudad, String descripcion) {

        Empresa empresa = new Empresa();
        empresa.setNombre(nombre);
        empresa.setCorreo(correo);
        empresa.setContrasenaHash(contrasena);
        empresa.setFechaCreacion(LocalDateTime.now());
        empresa.setCiudad(ciudad);
        empresa.setDescripcion(descripcion);

        empresaRepositorio.save(empresa);

        return true;

    }
}