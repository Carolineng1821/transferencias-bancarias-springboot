
package com.bancaria.integration;

import com.bancaria.entity.Cuenta;
import com.bancaria.integration.dto.ValidacionBancariaRequest;
import com.bancaria.integration.dto.ValidacionBancariaResponse;
import com.bancaria.integration.exception.ConectorTimeoutException;
import com.bancaria.integration.exception.IntegracionBancariaException;
import com.bancaria.integration.exception.RespuestaBancariaInvalidaException;
import com.bancaria.repository.CuentaRepository;
import com.bancaria.repository.TransferenciaRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class IntegracionBancariaTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CuentaRepository cuentaRepository;

    @Autowired
    private TransferenciaRepository transferenciaRepository;

    @MockBean
    private ConectorBancario conectorBancario;

    @Value("${bank.security.user-password}")
    private String userPassword;

    private Cuenta origen;
    private Cuenta destino;
    private String clave;

    @BeforeEach
    void prepararDatos() {

        clave = "TRF-INT-" + UUID.randomUUID();

        origen = crearCuenta("Cuenta origen", "100000.00");
        destino = crearCuenta("Cuenta destino", "500.00");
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

    private String crearJson(String importe) {

        return "{"
                + "\"cuentaOrigenId\":" + origen.getId() + ","
                + "\"cuentaDestinoId\":" + destino.getId() + ","
                + "\"importe\":" + importe + ","
                + "\"claveIdempotencia\":\"" + clave + "\","
                + "\"descripcion\":\"Prueba integracion bancaria\""
                + "}";
    }

    private void autorizarOperacion() {

        when(conectorBancario.validar(
                any(ValidacionBancariaRequest.class)))
                .thenReturn(new ValidacionBancariaResponse(
                        true,
                        "00",
                        "Operacion autorizada",
                        clave
                ));
    }

    private void verificarSaldos(
            String saldoOrigen,
            String saldoDestino) {

        Cuenta origenActual = cuentaRepository
                .findById(origen.getId()).get();

        Cuenta destinoActual = cuentaRepository
                .findById(destino.getId()).get();

        assertEquals(0, new BigDecimal(saldoOrigen)
                .compareTo(origenActual.getSaldo()));

        assertEquals(0, new BigDecimal(saldoDestino)
                .compareTo(destinoActual.getSaldo()));
    }

    private void verificarSinTransferencia() {

        verificarSaldos("100000.00", "500.00");

        assertFalse(
                transferenciaRepository
                        .existsByClaveIdempotencia(clave)
        );
    }

    @Test
    void debeProcesarOperacionAutorizada() throws Exception {

        autorizarOperacion();

        mockMvc.perform(post("/transferencias")
                        .with(httpBasic("usuario", userPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(crearJson("200.00")))
                .andExpect(status().isCreated());

        verificarSaldos("99800.00", "700.00");

        assertTrue(
                transferenciaRepository
                        .existsByClaveIdempotencia(clave)
        );
    }

    @Test
    void debeRechazarOperacionSinModificarSaldos() throws Exception {

        when(conectorBancario.validar(
                any(ValidacionBancariaRequest.class)))
                .thenReturn(new ValidacionBancariaResponse(
                        false,
                        "01",
                        "La operacion supera el limite permitido",
                        clave
                ));

        mockMvc.perform(post("/transferencias")
                        .with(httpBasic("usuario", userPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(crearJson("50000.01")))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.status").value(422));

        verificarSinTransferencia();
    }

    @Test
    void debeManejarTimeoutSinModificarSaldos() throws Exception {

        when(conectorBancario.validar(
                any(ValidacionBancariaRequest.class)))
                .thenThrow(new ConectorTimeoutException(
                        "Tiempo de espera agotado"
                ));

        mockMvc.perform(post("/transferencias")
                        .with(httpBasic("usuario", userPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(crearJson("200.00")))
                .andExpect(status().isGatewayTimeout())
                .andExpect(jsonPath("$.status").value(504));

        verificarSinTransferencia();
    }

    @Test
    void debeManejarRespuestaInvalida() throws Exception {

        when(conectorBancario.validar(
                any(ValidacionBancariaRequest.class)))
                .thenThrow(new RespuestaBancariaInvalidaException(
                        "Respuesta bancaria invalida"
                ));

        mockMvc.perform(post("/transferencias")
                        .with(httpBasic("usuario", userPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(crearJson("200.00")))
                .andExpect(status().isBadGateway())
                .andExpect(jsonPath("$.status").value(502));

        verificarSinTransferencia();
    }

    @Test
    void debeManejarErrorIntegracion() throws Exception {

        when(conectorBancario.validar(
                any(ValidacionBancariaRequest.class)))
                .thenThrow(new IntegracionBancariaException(
                        "Error de comunicacion bancaria"
                ));

        mockMvc.perform(post("/transferencias")
                        .with(httpBasic("usuario", userPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(crearJson("200.00")))
                .andExpect(status().isBadGateway())
                .andExpect(jsonPath("$.status").value(502));

        verificarSinTransferencia();
    }

    @Test
    void debeConservarIdempotencia() throws Exception {

        autorizarOperacion();

        String json = crearJson("200.00");

        mockMvc.perform(post("/transferencias")
                        .with(httpBasic("usuario", userPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/transferencias")
                        .with(httpBasic("usuario", userPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk());

        verificarSaldos("99800.00", "700.00");

        verify(conectorBancario, times(1))
                .validar(any(ValidacionBancariaRequest.class));
    }
}