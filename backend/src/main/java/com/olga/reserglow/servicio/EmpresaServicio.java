package com.olga.reserglow.servicio;

import com.olga.reserglow.entidad.Empresa;
import com.olga.reserglow.excepciones.ValidacionDatosExcepcion;
import com.olga.reserglow.repositorio.EmpresaRepositorio;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class EmpresaServicio {

    private final EmpresaRepositorio empresaRepositorio;

    public EmpresaServicio(EmpresaRepositorio empresaRepositorio) {
        this.empresaRepositorio = empresaRepositorio;
    }

    public void guardarEmpresa(String correo, String contrasena, String nombre, String ciudad, String descripcion) {

        Empresa empresa = new Empresa();
        empresa.setNombre(nombre);
        empresa.setCorreo(correo);
        empresa.setContrasenaHash(contrasena);
        empresa.setFechaCreacion(LocalDateTime.now());
        empresa.setCiudad(ciudad);
        empresa.setDescripcion(descripcion);

        boolean existeEmpresa = empresaRepositorio.existsByNombreAndCorreo(nombre, correo);
        if (existeEmpresa) {
            throw new ValidacionDatosExcepcion(Collections.singletonList("La empresa ya existe"));
        } else {
            empresaRepositorio.save(empresa);
        }
    }

    public List<Empresa> obtenerEmpresas(String nombreServicio) {

        return EmpresaRepositorio.obtenerEmpresas(nombreServicio);

    }
}