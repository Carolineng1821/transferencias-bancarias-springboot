
package com.bancaria.integration.exception;

public class ConectorTimeoutException
        extends IntegracionBancariaException {

    public ConectorTimeoutException(String mensaje) {
        super(mensaje);
    }
}
