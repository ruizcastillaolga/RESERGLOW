package com.olga.reserglow.servicio;

import com.olga.reserglow.entidad.Cliente;
import com.olga.reserglow.repositorio.ClienteRepositorio;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ClienteServicio {

    private final ClienteRepositorio clienteRepositorio;

    public ClienteServicio(ClienteRepositorio clienteRepositorio) {
        this.clienteRepositorio = clienteRepositorio;
    }

    public boolean guardarCliente(String nombre, String correo, String contrasena) {

        Cliente cliente = new Cliente();
        cliente.setNombre(nombre);
        cliente.setCorreo(correo);
        cliente.setContrasenaHash(contrasena);
        cliente.setFechaCreacion(LocalDateTime.now());

        clienteRepositorio.save(cliente);

        return true;

    }
}
