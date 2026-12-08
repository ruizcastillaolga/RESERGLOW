package com.olga.reserglow.excepciones;

import java.util.List;

public class ValidacionDatosExcepcion extends RuntimeException {
    private final List<String> errores;

    public ValidacionDatosExcepcion(List<String> errores) {
        this.errores = errores;
    }

    public List<String> getErrores() {
        return errores;
    }
}
