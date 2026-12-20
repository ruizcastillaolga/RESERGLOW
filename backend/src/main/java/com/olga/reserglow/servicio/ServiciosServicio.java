package com.olga.reserglow.servicio;


import com.olga.reserglow.entidad.Empresa;
import com.olga.reserglow.entidad.Servicios;
import com.olga.reserglow.repositorio.EmpresaRepositorio;
import com.olga.reserglow.repositorio.ServicioRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiciosServicio {

    private final ServicioRepositorio servicioRepositorio;

    public ServiciosServicio(ServicioRepositorio servicioRepositorio) {
        this.servicioRepositorio = servicioRepositorio;
    }

    public List<Servicios> obtenerServicios() {

        return servicioRepositorio.obtenerServicios();

    }

}
