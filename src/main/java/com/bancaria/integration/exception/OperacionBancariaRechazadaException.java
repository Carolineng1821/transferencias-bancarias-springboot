
package com.bancaria.integration.exception;

public class OperacionBancariaRechazadaException
        extends RuntimeException {

    public OperacionBancariaRechazadaException(String mensaje) {
        super(mensaje);
    }
}
