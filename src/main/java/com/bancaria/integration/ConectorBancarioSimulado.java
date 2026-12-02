
package com.bancaria.integration;

import com.bancaria.integration.dto.ValidacionBancariaRequest;
import com.bancaria.integration.dto.ValidacionBancariaResponse;
import com.bancaria.integration.exception.ConectorTimeoutException;
import com.bancaria.integration.exception.IntegracionBancariaException;
import com.bancaria.integration.exception.RespuestaBancariaInvalidaException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@Profile({"dev", "test"})
public class ConectorBancarioSimulado implements ConectorBancario {

    private static final BigDecimal LIMITE_OPERACION =
            new BigDecimal("50000.00");

    private final EscenarioIntegracion escenario;

    public ConectorBancarioSimulado(
            @Value("${bank.integration.scenario:NORMAL}")
            EscenarioIntegracion escenario) {

        this.escenario = escenario;
    }

    @Override
    public ValidacionBancariaResponse validar(
            ValidacionBancariaRequest request) {

        if (request == null
                || request.getImporte() == null
                || request.getImporte().signum() <= 0) {

            throw new IllegalArgumentException(
                    "La solicitud bancaria no es valida");
        }

        switch (escenario) {

            case TIMEOUT:
                throw new ConectorTimeoutException(
                        "Tiempo de espera agotado");

            case RESPUESTA_INVALIDA:
                throw new RespuestaBancariaInvalidaException(
                        "Respuesta bancaria invalida");

            case ERROR_INTEGRACION:
                throw new IntegracionBancariaException(
                        "Error de comunicacion bancaria");

            case NORMAL:
                return procesarValidacion(request);

            default:
                throw new IntegracionBancariaException(
                        "Escenario de integracion desconocido");
        }
    }

    private ValidacionBancariaResponse procesarValidacion(
            ValidacionBancariaRequest request) {

        if (request.getImporte().compareTo(LIMITE_OPERACION) > 0) {

            return new ValidacionBancariaResponse(
                    false,
                    "01",
                    "La operacion supera el limite permitido",
                    request.getReferencia()
            );
        }

        return new ValidacionBancariaResponse(
                true,
                "00",
                "Operacion autorizada",
                request.getReferencia()
        );
    }
}
