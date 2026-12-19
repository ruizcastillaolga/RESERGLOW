package com.olga.reserglow.controlador;
import com.olga.reserglow.datos.LoginAlta;
import com.olga.reserglow.excepciones.ValidacionDatosExcepcion;
import com.olga.reserglow.servicio.LoginServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/controladorlogin")
@CrossOrigin(origins = "*", methods= {RequestMethod.GET,RequestMethod.POST})

public class LoginControlador {
    private final LoginServicio servicio;

    public LoginControlador(LoginServicio servicio) {
        this.servicio = servicio;}


    @PostMapping

    public ResponseEntity<List<String>> validarLogin (@RequestBody LoginAlta login) {

        try {
            login.validar();

            servicio.validarLogin(login);

            return ResponseEntity.ok( Collections.singletonList("Login válido"));

        } catch (ValidacionDatosExcepcion exception) {
            return ResponseEntity.badRequest().body(exception.getErrores());
        }
    }
}