package com.olga.reserglow.servicio;

import com.olga.reserglow.datos.LoginAlta;
import com.olga.reserglow.excepciones.ValidacionDatosExcepcion;
import com.olga.reserglow.repositorio.ClienteRepositorio;
import com.olga.reserglow.repositorio.EmpresaRepositorio;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class LoginServicio {

    private final ClienteRepositorio clienteRepositorio;
    private final EmpresaRepositorio empresaRepositorio;


    public LoginServicio(ClienteRepositorio clienteRepositorio, EmpresaRepositorio empresaRepositorio) {
        this.clienteRepositorio = clienteRepositorio;
        this.empresaRepositorio = empresaRepositorio;

    }

    public void validarLogin(LoginAlta login) {
        String correo = login.getCorreo();
        String contrasena = login.getContrasena();

        boolean existeCliente = clienteRepositorio.existsByCorreoAndContrasenaHash(correo, contrasena);
        boolean existeEmpresa = empresaRepositorio.existsByCorreoAndContrasenaHash(correo, contrasena);

        if (!existeCliente && !existeEmpresa) {
            throw new ValidacionDatosExcepcion(Collections.singletonList("Correo o contraseña incorrectos"));
        }
    }


}
