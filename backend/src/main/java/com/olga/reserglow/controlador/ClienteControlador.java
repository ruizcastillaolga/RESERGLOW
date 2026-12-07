package com.olga.reserglow.controlador;

import com.olga.reserglow.datos.ClienteAlta;
import com.olga.reserglow.servicio.ClienteServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/controladorclientes")
public class ClienteControlador {

    private final ClienteServicio servicio;

    public ClienteControlador(ClienteServicio servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public ResponseEntity<List<String>> crearCliente(@RequestBody ClienteAlta cliente) {

        List<String> errores = cliente.validar();
        if(!errores.isEmpty()) {
            return ResponseEntity.badRequest().body(errores);
        }

        boolean resultado = servicio.guardarCliente(
            cliente.getNombre(),
            cliente.getCorreo(),
            cliente.getContrasena()
        );

        if(resultado == true) {
            return ResponseEntity.ok(Collections.singletonList("Cliente creado correctamente"));
        } else {
            return ResponseEntity.badRequest().body(Collections.singletonList("Error al crear el cliente"));
        }
    }
}
