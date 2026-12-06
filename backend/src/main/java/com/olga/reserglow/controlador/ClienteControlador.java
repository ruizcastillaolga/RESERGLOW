package com.olga.reserglow.controlador;

import com.olga.reserglow.datos.ClienteAlta;
import com.olga.reserglow.servicio.ClienteServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/controladorclientes")
public class ClienteControlador {

    private final ClienteServicio servicio;

    public ClienteControlador(ClienteServicio servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public ResponseEntity<String> crearCliente(@RequestBody ClienteAlta cliente) {

        boolean resultado = servicio.guardarCliente(
            cliente.getNombre(),
            cliente.getCorreo(),
            cliente.getContrasena()
        );

        if(resultado == true) {
            return ResponseEntity.ok("Cliente creado correctamente");
        } else {
            return ResponseEntity.badRequest().body("Error al crear el cliente");
        }
    }
}
