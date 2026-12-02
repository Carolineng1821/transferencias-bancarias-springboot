
package com.bancaria.integration.dto;

public class ValidacionBancariaResponse {

    private final boolean autorizada;
    private final String codigo;
    private final String mensaje;
    private final String referencia;

    public ValidacionBancariaResponse(
            boolean autorizada,
            String codigo,
            String mensaje,
            String referencia) {

        this.autorizada = autorizada;
        this.codigo = codigo;
        this.mensaje = mensaje;
        this.referencia = referencia;
    }

    public boolean isAutorizada() {
        return autorizada;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getReferencia() {
        return referencia;
    }
}
