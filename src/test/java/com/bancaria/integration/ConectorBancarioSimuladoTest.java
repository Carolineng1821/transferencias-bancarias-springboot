
package com.bancaria.integration;

import com.bancaria.integration.dto.ValidacionBancariaRequest;
import com.bancaria.integration.dto.ValidacionBancariaResponse;
import com.bancaria.integration.exception.ConectorTimeoutException;
import com.bancaria.integration.exception.IntegracionBancariaException;
import com.bancaria.integration.exception.RespuestaBancariaInvalidaException;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ConectorBancarioSimuladoTest {

    private ValidacionBancariaRequest crearSolicitud(String importe) {

        return new ValidacionBancariaRequest(
                "1000000001",
                "1000000002",
                new BigDecimal(importe),
                "TRF-TEST-001"
        );
    }

    @Test
    void debeAutorizarOperacionValida() {

        ConectorBancario conector =
                new ConectorBancarioSimulado(
                        EscenarioIntegracion.NORMAL);

        ValidacionBancariaResponse respuesta =
                conector.validar(crearSolicitud("1000.00"));

        assertTrue(respuesta.isAutorizada());
        assertEquals("00", respuesta.getCodigo());
        assertEquals("TRF-TEST-001", respuesta.getReferencia());
    }

    @Test
    void debeAutorizarImporteEnElLimite() {

        ConectorBancario conector =
                new ConectorBancarioSimulado(
                        EscenarioIntegracion.NORMAL);

        ValidacionBancariaResponse respuesta =
                conector.validar(crearSolicitud("50000.00"));

        assertTrue(respuesta.isAutorizada());
        assertEquals("00", respuesta.getCodigo());
    }

    @Test
    void debeRechazarImporteSuperiorAlLimite() {

        ConectorBancario conector =
                new ConectorBancarioSimulado(
                        EscenarioIntegracion.NORMAL);

        ValidacionBancariaResponse respuesta =
                conector.validar(crearSolicitud("50000.01"));

        assertFalse(respuesta.isAutorizada());
        assertEquals("01", respuesta.getCodigo());
    }

    @Test
    void debeSimularTimeout() {

        ConectorBancario conector =
                new ConectorBancarioSimulado(
                        EscenarioIntegracion.TIMEOUT);

        assertThrows(
                ConectorTimeoutException.class,
                () -> conector.validar(
                        crearSolicitud("1000.00"))
        );
    }

    @Test
    void debeSimularRespuestaInvalida() {

        ConectorBancario conector =
                new ConectorBancarioSimulado(
                        EscenarioIntegracion.RESPUESTA_INVALIDA);

        assertThrows(
                RespuestaBancariaInvalidaException.class,
                () -> conector.validar(
                        crearSolicitud("1000.00"))
        );
    }

    @Test
    void debeSimularErrorIntegracion() {

        ConectorBancario conector =
                new ConectorBancarioSimulado(
                        EscenarioIntegracion.ERROR_INTEGRACION);

        assertThrows(
                IntegracionBancariaException.class,
                () -> conector.validar(
                        crearSolicitud("1000.00"))
        );
    }

    @Test
    void debeRechazarImporteNegativo() {

        ConectorBancario conector =
                new ConectorBancarioSimulado(
                        EscenarioIntegracion.NORMAL);

        assertThrows(
                IllegalArgumentException.class,
                () -> conector.validar(
                        crearSolicitud("-100.00"))
        );
    }

    @Test
    void debeRechazarImporteCero() {

        ConectorBancario conector =
                new ConectorBancarioSimulado(
                        EscenarioIntegracion.NORMAL);

        assertThrows(
                IllegalArgumentException.class,
                () -> conector.validar(
                        crearSolicitud("0.00"))
        );
    }

    @Test
    void debeRechazarSolicitudNula() {

        ConectorBancario conector =
                new ConectorBancarioSimulado(
                        EscenarioIntegracion.NORMAL);

        assertThrows(
                IllegalArgumentException.class,
                () -> conector.validar(null)
        );
    }

    @Test
    void debeRechazarImporteNulo() {

        ConectorBancario conector =
                new ConectorBancarioSimulado(
                        EscenarioIntegracion.NORMAL);

        ValidacionBancariaRequest solicitud =
                new ValidacionBancariaRequest(
                        "1000000001",
                        "1000000002",
                        null,
                        "TRF-TEST-001"
                );

        assertThrows(
                IllegalArgumentException.class,
                () -> conector.validar(solicitud)
        );
    }
}
