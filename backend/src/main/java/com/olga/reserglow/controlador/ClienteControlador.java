package com.olga.reserglow.controlador;

import com.olga.reserglow.datos.ClienteAlta;
import com.olga.reserglow.excepciones.ValidacionDatosExcepcion;
import com.olga.reserglow.servicio.ClienteServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/controladorclientes")
@CrossOrigin(origins = "*", methods= {RequestMethod.GET,RequestMethod.POST})
public class ClienteControlador {

    private final ClienteServicio servicio;

    public ClienteControlador(ClienteServicio servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public ResponseEntity<List<String>> crearCliente(@RequestBody ClienteAlta cliente) {
        try {
            cliente.validar();

            servicio.guardarCliente(
                    cliente.getNombre(),
                    cliente.getCorreo(),
                    cliente.getContrasena()
            );

            return ResponseEntity.ok(Collections.singletonList("Cliente creado correctamente"));
        } catch (ValidacionDatosExcepcion exception) {
            return ResponseEntity.badRequest().body(exception.getErrores());
        }
    }
}
