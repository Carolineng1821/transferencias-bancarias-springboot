package com.bancaria.controller;

import com.bancaria.dto.CuentaRequest;
import com.bancaria.entity.Cuenta;
import com.bancaria.repository.CuentaRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class CuentaControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CuentaRepository cuentaRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Value("${bank.security.admin-password}")
    private String adminPassword;

    @Value("${bank.security.user-password}")
    private String userPassword;

    private String numeroCuentaUnico() {
        return "T" + UUID.randomUUID()
                .toString()
                .substring(0, 9);
    }

    private CuentaRequest solicitud(
            String numeroCuenta,
            String titular) {

        CuentaRequest request = new CuentaRequest();

        request.setNumeroCuenta(numeroCuenta);
        request.setTitular(titular);

        return request;
    }

    private Cuenta crearCuentaPrueba() {

        Cuenta cuenta = new Cuenta();

        cuenta.setNumeroCuenta(numeroCuentaUnico());
        cuenta.setTitular("Titular de prueba");
        cuenta.setSaldo(new BigDecimal("1000.00"));

        return cuentaRepository.saveAndFlush(cuenta);
    }

    @Test
    void debeCrearCuentaCorrectamente() throws Exception {

        String numero = numeroCuentaUnico();

        CuentaRequest request = solicitud(
                numero,
                "Titular nuevo"
        );

        mockMvc.perform(post("/cuentas")
                        .with(httpBasic("admin", adminPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.numeroCuenta").value(numero))
                .andExpect(jsonPath("$.titular").value("Titular nuevo"))
                .andExpect(jsonPath("$.saldo").value(0));
    }

    @Test
    void debeRechazarCuentaDuplicada() throws Exception {

        Cuenta cuenta = crearCuentaPrueba();

        CuentaRequest request = solicitud(
                cuenta.getNumeroCuenta(),
                "Otro titular"
        );

        mockMvc.perform(post("/cuentas")
                        .with(httpBasic("admin", adminPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isConflict());
    }

    @Test
    void debeConsultarCuentaExistente() throws Exception {

        Cuenta cuenta = crearCuentaPrueba();

        mockMvc.perform(get("/cuentas/{id}", cuenta.getId())
                        .with(httpBasic("usuario", userPassword)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(cuenta.getId()))
                .andExpect(jsonPath("$.numeroCuenta")
                        .value(cuenta.getNumeroCuenta()))
                .andExpect(jsonPath("$.saldo").value(1000.00));
    }

    @Test
    void debeRechazarCuentaInexistente() throws Exception {

        mockMvc.perform(get("/cuentas/{id}", Long.MAX_VALUE)
                        .with(httpBasic("usuario", userPassword)))
                .andExpect(status().isNotFound());
    }

    @Test
    void debeRechazarNumeroCuentaVacio() throws Exception {

        CuentaRequest request = solicitud(
                "",
                "Titular de prueba"
        );

        mockMvc.perform(post("/cuentas")
                        .with(httpBasic("admin", adminPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void debeRechazarTitularVacio() throws Exception {

        CuentaRequest request = solicitud(
                numeroCuentaUnico(),
                ""
        );

        mockMvc.perform(post("/cuentas")
                        .with(httpBasic("admin", adminPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void debeRechazarNumeroCuentaDemasiadoLargo()
            throws Exception {

        CuentaRequest request = solicitud(
                "123456789012345678901",
                "Titular de prueba"
        );

        mockMvc.perform(post("/cuentas")
                        .with(httpBasic("admin", adminPassword))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}