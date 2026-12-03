package com.bancaria.controller;

import com.bancaria.dto.TransferenciaRequest;
import com.bancaria.entity.Cuenta;
import com.bancaria.repository.CuentaRepository;
import com.bancaria.repository.TransferenciaRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class TransferenciaControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CuentaRepository cuentaRepository;

    @Autowired
    private TransferenciaRepository transferenciaRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Value("${bank.security.user-password}")
    private String userPassword;

    private Cuenta origen;
    private Cuenta destino;
    private String clave;

    @BeforeEach
    void prepararDatos() {

        transferenciaRepository.deleteAll();
        cuentaRepository.deleteAll();

        origen = crearCuenta("Cuenta origen", "1000.00");
        destino = crearCuenta("Cuenta destino", "500.00");

        clave = "TRF-REST-" + UUID.randomUUID();
    }

    private Cuenta crearCuenta(String titular, String saldo) {

        Cuenta cuenta = new Cuenta();

        cuenta.setNumeroCuenta(
                "T" + UUID.randomUUID().toString().substring(0, 9)
        );

        cuenta.setTitular(titular);
        cuenta.setSaldo(new BigDecimal(saldo));

        return cuentaRepository.saveAndFlush(cuenta);
    }

    private TransferenciaRequest solicitud(String importe) {

        TransferenciaRequest request = new TransferenciaRequest();

        request.setCuentaOrigenId(origen.getId());
        request.setCuentaDestinoId(destino.getId());
        request.setImporte(new BigDecimal(importe));
        request.setClaveIdempotencia(clave);
        request.setDescripcion("Transferencia de prueba REST");

        return request;
    }

    private ResultActions enviar(TransferenciaRequest request)
            throws Exception {

        return mockMvc.perform(post("/transferencias")
                .with(httpBasic("usuario", userPassword))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)));
    }

    private void verificarSaldos(
            String saldoOrigen,
            String saldoDestino) {

        assertEquals(
                new BigDecimal(saldoOrigen),
                cuentaRepository.findById(origen.getId())
                        .get().getSaldo()
        );

        assertEquals(
                new BigDecimal(saldoDestino),
                cuentaRepository.findById(destino.getId())
                        .get().getSaldo()
        );
    }

    private void verificarSinTransferencia() {

        assertEquals(0L, transferenciaRepository.count());

        verificarSaldos("1000.00", "500.00");
    }

    @Test
    void debeRechazarImporteNegativo() throws Exception {

        enviar(solicitud("-100.00"))
                .andExpect(status().isBadRequest());

        verificarSinTransferencia();
    }

    @Test
    void debeRechazarImporteCero() throws Exception {

        enviar(solicitud("0.00"))
                .andExpect(status().isBadRequest());

        verificarSinTransferencia();
    }

    @Test
    void debeRechazarImporteConTresDecimales()
            throws Exception {

        enviar(solicitud("100.123"))
                .andExpect(status().isBadRequest());

        verificarSinTransferencia();
    }

    @Test
    void debeRechazarTransferenciaMismaCuenta()
            throws Exception {

        TransferenciaRequest request = solicitud("100.00");

        request.setCuentaDestinoId(origen.getId());

        enviar(request)
                .andExpect(status().isBadRequest());

        verificarSinTransferencia();
    }

    @Test
    void debeRechazarCuentaDestinoInexistente()
            throws Exception {

        TransferenciaRequest request = solicitud("100.00");

        request.setCuentaDestinoId(Long.MAX_VALUE);

        enviar(request)
                .andExpect(status().isNotFound());

        verificarSinTransferencia();
    }

    @Test
    void debeRechazarSaldoInsuficiente() throws Exception {

        enviar(solicitud("1000.01"))
                .andExpect(status().isConflict());

        verificarSinTransferencia();
    }

    @Test
    void debeRechazarClaveIdempotenciaVacia()
            throws Exception {

        TransferenciaRequest request = solicitud("100.00");

        request.setClaveIdempotencia("");

        enviar(request)
                .andExpect(status().isBadRequest());

        verificarSinTransferencia();
    }

    @Test
    void debeRechazarCuentaOrigenNula() throws Exception {

        TransferenciaRequest request = solicitud("100.00");

        request.setCuentaOrigenId(null);

        enviar(request)
                .andExpect(status().isBadRequest());

        verificarSinTransferencia();
    }

    @Test
    void debeRechazarMismaClaveConImporteDiferente()
            throws Exception {

        enviar(solicitud("100.00"))
                .andExpect(status().isCreated());

        enviar(solicitud("200.00"))
                .andExpect(status().isConflict());

        assertEquals(1L, transferenciaRepository.count());

        verificarSaldos("900.00", "600.00");
    }

    @Test
    void debePermitirTransferirSaldoCompleto()
            throws Exception {

        enviar(solicitud("1000.00"))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.importe").value(1000.00))
                .andExpect(jsonPath("$.estado").value("PROCESADA"))
                .andExpect(jsonPath("$.claveIdempotencia").value(clave));

        assertEquals(1L, transferenciaRepository.count());

        verificarSaldos("0.00", "1500.00");
    }

    @Test
    void debePermitirImporteMinimo() throws Exception {

        enviar(solicitud("0.01"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.importe").value(0.01));

        assertEquals(1L, transferenciaRepository.count());

        verificarSaldos("999.99", "500.01");
    }

    @Test
    void debeRechazarTransferenciaInexistente()
            throws Exception {

        mockMvc.perform(get("/transferencias/{id}", Long.MAX_VALUE)
                        .with(httpBasic("usuario", userPassword)))
                .andExpect(status().isNotFound());

        verificarSinTransferencia();
    }

    @Test
    void debeRechazarClaveIdempotenciaDemasiadoLarga()
            throws Exception {

        TransferenciaRequest request = solicitud("100.00");

        request.setClaveIdempotencia(
                String.join("", java.util.Collections.nCopies(101, "A"))
        );

        enviar(request)
                .andExpect(status().isBadRequest());

        verificarSinTransferencia();
    }

    @Test
    void debeRechazarDescripcionDemasiadoLarga()
            throws Exception {

        TransferenciaRequest request = solicitud("100.00");

        request.setDescripcion(
                String.join("", java.util.Collections.nCopies(256, "A"))
        );

        enviar(request)
                .andExpect(status().isBadRequest());

        verificarSinTransferencia();
    }
}