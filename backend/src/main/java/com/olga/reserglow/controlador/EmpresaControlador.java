package com.olga.reserglow.controlador;

import com.olga.reserglow.datos.EmpresaAlta;
import com.olga.reserglow.servicio.EmpresaServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/controladorempresa")
public class EmpresaControlador {

    private final EmpresaServicio servicio;

    public EmpresaControlador(EmpresaServicio servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public ResponseEntity<String> crearEmpresa(@RequestBody EmpresaAlta empresa) {

        boolean resultado = servicio.guardarEmpresa(

                empresa.getCorreo(),
                empresa.getContrasena(),
                empresa.getNombre(),
                empresa.getCiudad(),
                empresa.getDescripcion());

        if (resultado == true) {
            return ResponseEntity.ok("Empresa creada correctamente");
        } else {
            return ResponseEntity.badRequest().body("Error al crear la empresa");
        }
    }
}

