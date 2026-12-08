package com.olga.reserglow.servicio;

import com.olga.reserglow.entidad.Cliente;
import com.olga.reserglow.excepciones.ValidacionDatosExcepcion;
import com.olga.reserglow.repositorio.ClienteRepositorio;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ClienteServicio {

    private final ClienteRepositorio clienteRepositorio;

    public ClienteServicio(ClienteRepositorio clienteRepositorio) {
        this.clienteRepositorio = clienteRepositorio;
    }

    public void guardarCliente(String nombre, String correo, String contrasena) {

        Cliente cliente = new Cliente();
        cliente.setNombre(nombre);
        cliente.setCorreo(correo);
        cliente.setContrasenaHash(contrasena);
        cliente.setFechaCreacion(LocalDateTime.now());

        boolean existeCliente = clienteRepositorio.existsByCorreo(correo);
        if (existeCliente) {
            throw new ValidacionDatosExcepcion(Collections.singletonList("El cliente ya existe"));
        } else {
            clienteRepositorio.save(cliente);
        }
    }
}
