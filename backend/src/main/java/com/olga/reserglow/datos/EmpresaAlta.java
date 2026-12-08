package com.olga.reserglow.datos;

import com.olga.reserglow.excepciones.ValidacionDatosExcepcion;

import java.util.ArrayList;
import java.util.List;

public class EmpresaAlta {

    private String correo;
    private String contrasena;
    private String nombre;
    private String ciudad;
    private String descripcion;

    public void validar() {

        List<String> errores = new ArrayList<>();
        if(correo == null || correo.isEmpty()) {
            errores.add("El correo no puede estar vacío");
        } else if(!correo.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            errores.add("El correo debe tener un formato válido");
        }
        if(contrasena == null || contrasena.isEmpty()) {
            errores.add("La contraseña no puede estar vacía");
        } else if(contrasena.length() < 5) {
            errores.add("La contraseña debe tener al menos 5 caracteres");
        } else if(!contrasena.matches("^(?=.*[A-Z])(?=.*\\d).*$")) {
            errores.add("La contraseña debe incluir al menos una mayúscula y un dígito");
        }
        if(nombre == null || nombre.isEmpty()) {
            errores.add("El nombre no puede estar vacío");
        }
        if(ciudad == null || ciudad.isEmpty()) {
            errores.add("La ciudad no puede estar vacía");
        }
        if(descripcion == null || descripcion.isEmpty()) {
            errores.add("La descripción no puede estar vacía");
        }

        if(!errores.isEmpty()) {
            throw new ValidacionDatosExcepcion(errores);
        }
    }

    public EmpresaAlta() {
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

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

}


