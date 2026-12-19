package com.olga.reserglow.datos;

import com.olga.reserglow.excepciones.ValidacionDatosExcepcion;

import java.util.ArrayList;
import java.util.List;

public class LoginAlta {

    private String correo;
    private String contrasena;

    public void validar() {
        List<String> errores = new ArrayList<>();
        if (correo == null || correo.isEmpty()) {
            errores.add("El correo no puede estar vacío");
        } else if(!correo.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            errores.add("El correo debe tener un formato válido");
        }

        if (contrasena == null || contrasena.isEmpty()) {
            errores.add("La contraseña no puede estar vacía");
        }

        if (!errores.isEmpty()) {
            throw new ValidacionDatosExcepcion(errores);
        }
    }

    public LoginAlta() {
    }

    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

}