package com.olga.reserglow.controlador;


import com.olga.reserglow.entidad.Servicios;
import com.olga.reserglow.servicio.ServiciosServicio;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/controladorServicios")
public class ServiciosContolador {

    private final ServiciosServicio servicio;

    public ServiciosContolador(ServiciosServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Servicios> obtenerServicios() {

        return servicio.obtenerServicios();
    }

}
