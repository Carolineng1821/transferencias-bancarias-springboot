package com.bancaria.batch.writer;

import com.bancaria.dto.TransferenciaRequest;
import com.bancaria.exception.SaldoInsuficienteException;
import com.bancaria.service.TransferenciaCoordinadorService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransferenciaWriterTest {

    @Mock
    private TransferenciaCoordinadorService coordinadorService;

    @InjectMocks
    private TransferenciaWriter writer;

    private TransferenciaRequest request;

    @BeforeEach
    void configurar() {

        request = crearRequest("BATCH-TEST-001");
    }

    private TransferenciaRequest crearRequest(String clave) {

        TransferenciaRequest solicitud =
                new TransferenciaRequest();

        solicitud.setCuentaOrigenId(1L);
        solicitud.setCuentaDestinoId(2L);
        solicitud.setImporte(new BigDecimal("100.00"));
        solicitud.setClaveIdempotencia(clave);
        solicitud.setDescripcion("Prueba Writer");

        return solicitud;
    }

    @Test
    void debeProcesarUnaTransferencia() {

        writer.write(Collections.singletonList(request));

        verify(coordinadorService, times(1))
                .realizarTransferencia(request);
    }

    @Test
    void debeProcesarVariasTransferencias() {

        TransferenciaRequest segunda =
                crearRequest("BATCH-TEST-002");

        writer.write(Arrays.asList(request, segunda));

        verify(coordinadorService, times(1))
                .realizarTransferencia(request);

        verify(coordinadorService, times(1))
                .realizarTransferencia(segunda);
    }

    @Test
    void noDebeProcesarListaVacia() {

        writer.write(Collections.emptyList());

        verifyNoInteractions(coordinadorService);
    }

    @Test
    void debePropagarErrorDeSaldoInsuficiente() {

        when(coordinadorService.realizarTransferencia(request))
                .thenThrow(new SaldoInsuficienteException(
                        "Saldo insuficiente"));

        assertThrows(SaldoInsuficienteException.class,
                () -> writer.write(
                        Collections.singletonList(request)));

        verify(coordinadorService, times(1))
                .realizarTransferencia(request);
    }

    @Test
    void debePropagarErrorTecnico() {

        when(coordinadorService.realizarTransferencia(request))
                .thenThrow(new RuntimeException(
                        "Error tecnico simulado"));

        assertThrows(RuntimeException.class,
                () -> writer.write(
                        Collections.singletonList(request)));
    }
}