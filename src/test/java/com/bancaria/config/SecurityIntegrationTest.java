
package com.bancaria.config;

import com.bancaria.entity.Cuenta;
import com.bancaria.repository.CuentaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class SecurityIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CuentaRepository cuentaRepository;

    @Value("${bank.security.user-password}")
    private String userPassword;

    @Value("${bank.security.admin-password}")
    private String adminPassword;

    private static final String CUENTA_JSON =
            "{\"numeroCuenta\":\"9999999991\","
                    + "\"titular\":\"Prueba automatizada\","
                    + "\"saldo\":1000.00}";

    @Test
    void rechazarSolicitudSinCredenciales() throws Exception {

        mockMvc.perform(get("/cuentas"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void rechazarPasswordIncorrecto() throws Exception {

        mockMvc.perform(get("/cuentas")
                        .with(httpBasic("usuario", "incorrecta")))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void permitirConsultaComoUsuario() throws Exception {

        mockMvc.perform(get("/cuentas")
                        .with(httpBasic("usuario", userPassword)))
                .andExpect(status().isOk());
    }

    @Test
    void impedirCreacionCuentaComoUsuario() throws Exception {

        mockMvc.perform(post("/cuentas")
                        .with(httpBasic("usuario", userPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(CUENTA_JSON))
                .andExpect(status().isForbidden());
    }

    @Test
    void permitirCreacionCuentaComoAdmin() throws Exception {

        mockMvc.perform(post("/cuentas")
                        .with(httpBasic("admin", adminPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(CUENTA_JSON))
                .andExpect(status().isCreated());
    }

    @Test
    void permitirConsultaTransferenciasComoAdmin() throws Exception {

        mockMvc.perform(get("/transferencias")
                        .with(httpBasic("admin", adminPassword)))
                .andExpect(status().isOk());
    }

    @Test
    void rechazarTransferenciaSinCredenciales() throws Exception {

        mockMvc.perform(post("/transferencias")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isUnauthorized());
    }


    @Test
    void permitirTransferenciaComoUsuario() throws Exception {

        Cuenta origen = new Cuenta();
        origen.setNumeroCuenta(
                "T" + UUID.randomUUID().toString().substring(0, 9));
        origen.setTitular("Cuenta origen test");
        origen.setSaldo(new BigDecimal("1000.00"));

        cuentaRepository.saveAndFlush(origen);

        Cuenta destino = new Cuenta();
        destino.setNumeroCuenta(
                "T" + UUID.randomUUID().toString().substring(0, 9));
        destino.setTitular("Cuenta destino test");
        destino.setSaldo(new BigDecimal("500.00"));

        cuentaRepository.saveAndFlush(destino);

        String json = "{"
                + "\"cuentaOrigenId\":" + origen.getId() + ","
                + "\"cuentaDestinoId\":" + destino.getId() + ","
                + "\"importe\":100.00,"
                + "\"claveIdempotencia\":\"SEC-" + UUID.randomUUID() + "\","
                + "\"descripcion\":\"Transferencia autenticada\""
                + "}";

        mockMvc.perform(post("/transferencias")
                        .with(httpBasic("usuario", userPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated());
    }

}
