package com.bancaria.batch.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobInstance;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.launch.JobLauncher;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class TransferenciaBatchSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JobLauncher jobLauncher;

    @Value("${bank.security.user-password}")
    private String userPassword;

    @Value("${bank.security.admin-password}")
    private String adminPassword;

    private static final String URL =
            "/batch/transferencias/ejecutar";

    @BeforeEach
    void configurar() {
        reset(jobLauncher);
    }

    @Test
    void debeRechazarPeticionSinAutenticacion()
            throws Exception {

        mockMvc.perform(post(URL)
                        .param("lote", "LOTE-TEST-001"))
                .andExpect(status().isUnauthorized());

        verifyNoInteractions(jobLauncher);
    }

    @Test
    void debeRechazarCredencialesIncorrectas()
            throws Exception {

        mockMvc.perform(post(URL)
                        .param("lote", "LOTE-TEST-002")
                        .with(httpBasic("admin", "incorrecta")))
                .andExpect(status().isUnauthorized());

        verifyNoInteractions(jobLauncher);
    }

    @Test
    void debeRechazarUsuarioSinPermisos()
            throws Exception {

        mockMvc.perform(post(URL)
                        .param("lote", "LOTE-TEST-003")
                        .with(httpBasic("usuario", userPassword)))
                .andExpect(status().isForbidden());

        verifyNoInteractions(jobLauncher);
    }

    @Test
    void debePermitirEjecucionAlAdministrador()
            throws Exception {

        JobInstance instancia =
                new JobInstance(1L, "transferenciaJob");

        JobExecution ejecucion =
                new JobExecution(instancia, 1L,
                        new JobParameters(), null);

        ejecucion.setStatus(BatchStatus.COMPLETED);

        when(jobLauncher.run(
                any(Job.class),
                any(JobParameters.class)))
                .thenReturn(ejecucion);

        mockMvc.perform(post(URL)
                        .param("lote", "LOTE-TEST-004")
                        .with(httpBasic("admin", adminPassword)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado")
                        .value("COMPLETED"))
                .andExpect(jsonPath("$.lote")
                        .value("LOTE-TEST-004"));

        verify(jobLauncher, times(1))
                .run(any(Job.class),
                        any(JobParameters.class));
    }
}