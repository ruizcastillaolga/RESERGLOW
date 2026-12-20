package com.olga.reserglow.controlador;

import com.olga.reserglow.datos.EmpresaAlta;
import com.olga.reserglow.entidad.Empresa;
import com.olga.reserglow.excepciones.ValidacionDatosExcepcion;
import com.olga.reserglow.servicio.EmpresaServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;


@RestController
@RequestMapping("/controladorempresa")
@CrossOrigin(origins = "*", methods= {RequestMethod.GET,RequestMethod.POST})
public class EmpresaControlador {

    private final EmpresaServicio servicio;

    public EmpresaControlador(EmpresaServicio servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public ResponseEntity<List<String>> crearEmpresa(@RequestBody EmpresaAlta empresa) {

        try {
            empresa.validar();

            servicio.guardarEmpresa(
                    empresa.getCorreo(),
                    empresa.getContrasena(),
                    empresa.getNombre(),
                    empresa.getCiudad(),
                    empresa.getDescripcion()
            );

            return ResponseEntity.ok(Collections.singletonList("Empresa creada correctamente"));
        } catch (ValidacionDatosExcepcion exception) {
            return ResponseEntity.badRequest().body(exception.getErrores());
        }
    }
    @GetMapping
    public List<Empresa>obtenerEmpresas(String nombreServicio){

        return servicio.obtenerEmpresas(nombreServicio);

    }
}

