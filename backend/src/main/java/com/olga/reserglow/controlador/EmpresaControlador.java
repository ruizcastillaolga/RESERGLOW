package com.olga.reserglow.controlador;

import com.olga.reserglow.datos.EmpresaAlta;
import com.olga.reserglow.servicio.EmpresaServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;


@RestController
@RequestMapping("/controladorempresa")
public class EmpresaControlador {

    private final EmpresaServicio servicio;

    public EmpresaControlador(EmpresaServicio servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public ResponseEntity<List<String>> crearEmpresa(@RequestBody EmpresaAlta empresa) {

        List<String> errores = empresa.validar();
        if(!errores.isEmpty()) {
            return ResponseEntity.badRequest().body(errores);
        }

        boolean resultado = servicio.guardarEmpresa(

                empresa.getCorreo(),
                empresa.getContrasena(),
                empresa.getNombre(),
                empresa.getCiudad(),
                empresa.getDescripcion());

        if (resultado == true) {
            return ResponseEntity.ok(Collections.singletonList("Empresa creada correctamente"));
        } else {
            return ResponseEntity.badRequest().body(Collections.singletonList("Error al crear la empresa"));
        }
    }
}

