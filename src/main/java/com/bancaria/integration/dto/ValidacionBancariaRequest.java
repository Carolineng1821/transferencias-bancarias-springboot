
package com.bancaria.integration.dto;

import java.math.BigDecimal;

public class ValidacionBancariaRequest {

    private final String numeroCuentaOrigen;
    private final String numeroCuentaDestino;
    private final BigDecimal importe;
    private final String referencia;

    public ValidacionBancariaRequest(
            String numeroCuentaOrigen,
            String numeroCuentaDestino,
            BigDecimal importe,
            String referencia) {

        this.numeroCuentaOrigen = numeroCuentaOrigen;
        this.numeroCuentaDestino = numeroCuentaDestino;
        this.importe = importe;
        this.referencia = referencia;
    }

    public String getNumeroCuentaOrigen() {
        return numeroCuentaOrigen;
    }

    public String getNumeroCuentaDestino() {
        return numeroCuentaDestino;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public String getReferencia() {
        return referencia;
    }
}
