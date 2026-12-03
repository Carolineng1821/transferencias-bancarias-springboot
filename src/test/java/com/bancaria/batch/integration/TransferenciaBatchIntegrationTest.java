package com.bancaria.batch.integration;

import com.bancaria.batch.dto.TransferenciaCsv;
import com.bancaria.integration.ConectorBancario;
import com.bancaria.integration.dto.ValidacionBancariaRequest;
import com.bancaria.integration.dto.ValidacionBancariaResponse;
import com.bancaria.repository.CuentaRepository;
import com.bancaria.repository.TransferenciaRepository;
import com.bancaria.integration.exception.ConectorTimeoutException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.test.JobLauncherTestUtils;
import org.springframework.batch.test.JobRepositoryTestUtils;
import org.springframework.batch.test.context.SpringBatchTest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.reset;
import static org.mockito.Mockito.when;

@SpringBatchTest
@SpringBootTest
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class TransferenciaBatchIntegrationTest {

    @Autowired
    private JobLauncherTestUtils jobLauncherTestUtils;

    @Autowired
    private JobRepositoryTestUtils jobRepositoryTestUtils;

    @Autowired
    private CuentaRepository cuentaRepository;

    @Autowired
    private TransferenciaRepository transferenciaRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private FlatFileItemReader<TransferenciaCsv> transferenciaCsvReader;

    @MockBean
    private ConectorBancario conectorBancario;

    @BeforeEach
    void prepararDatos() {

        String baseDatos = jdbcTemplate.queryForObject(
                "SELECT DATABASE()", String.class);

        assertEquals("transferencias_bancarias_test",
                baseDatos);

        jobRepositoryTestUtils.removeJobExecutions();

        transferenciaRepository.deleteAll();
        cuentaRepository.deleteAll();

        jdbcTemplate.update(
                "INSERT INTO cuentas " +
                        "(id, numero_cuenta, titular, saldo) " +
                        "VALUES (?, ?, ?, ?)",
                1L,
                "1000000001",
                "Cuenta origen prueba",
                new BigDecimal("1000.00"));

        jdbcTemplate.update(
                "INSERT INTO cuentas " +
                        "(id, numero_cuenta, titular, saldo) " +
                        "VALUES (?, ?, ?, ?)",
                2L,
                "1000000002",
                "Cuenta destino prueba",
                new BigDecimal("500.00"));

        when(conectorBancario.validar(
                any(ValidacionBancariaRequest.class)))
                .thenAnswer(invocation -> {

                    ValidacionBancariaRequest solicitud =
                            invocation.getArgument(0);

                    return new ValidacionBancariaResponse(
                            true,
                            "00",
                            "Operacion autorizada",
                            solicitud.getReferencia());
                });
    }

    private JobParameters parametros(String lote) {

        return new JobParametersBuilder()
                .addString("lote", lote)
                .toJobParameters();
    }

    private void verificarSaldos() {

        assertEquals(new BigDecimal("875.00"),
                cuentaRepository.findById(1L)
                        .get().getSaldo());

        assertEquals(new BigDecimal("625.00"),
                cuentaRepository.findById(2L)
                        .get().getSaldo());
    }

    private void verificarEjecucion(JobExecution ejecucion) {

        assertEquals(BatchStatus.COMPLETED,
                ejecucion.getStatus());

        assertEquals(1,
                ejecucion.getStepExecutions().size());

        StepExecution step = ejecucion
                .getStepExecutions()
                .iterator().next();

        assertEquals(3, step.getReadCount());
        assertEquals(3, step.getWriteCount());
        assertEquals(0, step.getSkipCount());
    }

    @Test
    void debeProcesarTransferenciasCorrectamente()
            throws Exception {

        JobExecution ejecucion =
                jobLauncherTestUtils.launchJob(
                        parametros("LOTE-TEST-001"));

        verificarEjecucion(ejecucion);

        assertEquals(3L,
                transferenciaRepository.count());

        assertTrue(transferenciaRepository
                .existsByClaveIdempotencia("BATCH-001"));

        assertTrue(transferenciaRepository
                .existsByClaveIdempotencia("BATCH-002"));

        assertTrue(transferenciaRepository
                .existsByClaveIdempotencia("BATCH-003"));

        verificarSaldos();
    }

    @Test
    void debeImpedirRepetirLoteCompletado()
            throws Exception {

        JobParameters parametros =
                parametros("LOTE-TEST-002");

        JobExecution primera =
                jobLauncherTestUtils.launchJob(parametros);

        verificarEjecucion(primera);

        assertThrows(
                JobInstanceAlreadyCompleteException.class,
                () -> jobLauncherTestUtils.launchJob(parametros));

        assertEquals(3L,
                transferenciaRepository.count());

        verificarSaldos();
    }

    @Test
    void debeEvitarDuplicadosConOtroLote()
            throws Exception {

        JobExecution primera =
                jobLauncherTestUtils.launchJob(
                        parametros("LOTE-TEST-003"));

        verificarEjecucion(primera);

        JobExecution segunda =
                jobLauncherTestUtils.launchJob(
                        parametros("LOTE-TEST-004"));

        verificarEjecucion(segunda);

        assertNotEquals(
                primera.getJobInstance().getId(),
                segunda.getJobInstance().getId());

        assertEquals(3L,
                transferenciaRepository.count());

        verificarSaldos();
    }

    @Test
    void debeOmitirTransferenciasSinSaldoSuficiente()
            throws Exception {

        jdbcTemplate.update(
                "UPDATE cuentas SET saldo = ? WHERE id = ?",
                new BigDecimal("40.00"), 1L);

        JobExecution ejecucion =
                jobLauncherTestUtils.launchJob(
                        parametros("LOTE-SALDO-INSUFICIENTE"));

        assertEquals(BatchStatus.COMPLETED,
                ejecucion.getStatus());

        StepExecution step = ejecucion
                .getStepExecutions()
                .iterator().next();

        assertEquals(3, step.getReadCount());
        assertEquals(1, step.getWriteCount());
        assertEquals(2, step.getWriteSkipCount());

        assertEquals(1L,
                transferenciaRepository.count());

        assertFalse(transferenciaRepository
                .existsByClaveIdempotencia("BATCH-001"));

        assertFalse(transferenciaRepository
                .existsByClaveIdempotencia("BATCH-002"));

        assertTrue(transferenciaRepository
                .existsByClaveIdempotencia("BATCH-003"));

        assertEquals(new BigDecimal("65.00"),
                cuentaRepository.findById(1L)
                        .get().getSaldo());

        assertEquals(new BigDecimal("475.00"),
                cuentaRepository.findById(2L)
                        .get().getSaldo());
    }

    @Test
    void debeOmitirTransferenciasConCuentaInexistente()
            throws Exception {

        cuentaRepository.deleteById(2L);

        JobExecution ejecucion =
                jobLauncherTestUtils.launchJob(
                        parametros("LOTE-CUENTA-INEXISTENTE"));

        assertEquals(BatchStatus.COMPLETED,
                ejecucion.getStatus());

        StepExecution step = ejecucion
                .getStepExecutions()
                .iterator().next();

        assertEquals(3, step.getReadCount());
        assertEquals(0, step.getWriteCount());
        assertEquals(3, step.getWriteSkipCount());

        assertEquals(0L,
                transferenciaRepository.count());

        assertEquals(new BigDecimal("1000.00"),
                cuentaRepository.findById(1L)
                        .get().getSaldo());
    }

    @Test
    void debeOmitirTransferenciaRechazadaPorBanco()
            throws Exception {

        when(conectorBancario.validar(
                any(ValidacionBancariaRequest.class)))
                .thenAnswer(invocation -> {

                    ValidacionBancariaRequest solicitud =
                            invocation.getArgument(0);

                    boolean autorizada =
                            !"BATCH-002".equals(
                                    solicitud.getReferencia());

                    return new ValidacionBancariaResponse(
                            autorizada,
                            autorizada ? "00" : "01",
                            autorizada ? "Autorizada" : "Rechazada",
                            solicitud.getReferencia());
                });

        JobExecution ejecucion =
                jobLauncherTestUtils.launchJob(
                        parametros("LOTE-RECHAZO"));

        assertEquals(BatchStatus.COMPLETED,
                ejecucion.getStatus());

        StepExecution step = ejecucion
                .getStepExecutions()
                .iterator().next();

        assertEquals(3, step.getReadCount());
        assertEquals(2, step.getWriteCount());
        assertEquals(1, step.getWriteSkipCount());

        assertEquals(2L,
                transferenciaRepository.count());

        assertFalse(transferenciaRepository
                .existsByClaveIdempotencia("BATCH-002"));

        assertEquals(new BigDecimal("925.00"),
                cuentaRepository.findById(1L)
                        .get().getSaldo());

        assertEquals(new BigDecimal("575.00"),
                cuentaRepository.findById(2L)
                        .get().getSaldo());
    }

    @Test
    void debeRecuperarLoteFallidoSinDuplicarTransferencias()
            throws Exception {

        when(conectorBancario.validar(
                any(ValidacionBancariaRequest.class)))
                .thenAnswer(invocation -> {

                    ValidacionBancariaRequest solicitud =
                            invocation.getArgument(0);

                    if ("BATCH-002".equals(
                            solicitud.getReferencia())) {

                        throw new ConectorTimeoutException(
                                "Timeout simulado");
                    }

                    return new ValidacionBancariaResponse(
                            true,
                            "00",
                            "Autorizada",
                            solicitud.getReferencia());
                });

        JobParameters parametros =
                parametros("LOTE-RECUPERACION");

        JobExecution primera =
                jobLauncherTestUtils.launchJob(parametros);

        assertEquals(BatchStatus.FAILED,
                primera.getStatus());

        assertEquals(1L,
                transferenciaRepository.count());

        assertTrue(transferenciaRepository
                .existsByClaveIdempotencia("BATCH-001"));

        assertEquals(new BigDecimal("900.00"),
                cuentaRepository.findById(1L)
                        .get().getSaldo());

        assertEquals(new BigDecimal("600.00"),
                cuentaRepository.findById(2L)
                        .get().getSaldo());

        // Simulamos que el servicio bancario
        // vuelve a estar disponible.

        reset(conectorBancario);

        when(conectorBancario.validar(
                any(ValidacionBancariaRequest.class)))
                .thenAnswer(invocation -> {

                    ValidacionBancariaRequest solicitud =
                            invocation.getArgument(0);

                    return new ValidacionBancariaResponse(
                            true,
                            "00",
                            "Autorizada",
                            solicitud.getReferencia());
                });

        JobExecution segunda =
                jobLauncherTestUtils.launchJob(parametros);

        assertEquals(BatchStatus.COMPLETED,
                segunda.getStatus());

        assertEquals(
                primera.getJobInstance().getId(),
                segunda.getJobInstance().getId());

        assertNotEquals(
                primera.getId(),
                segunda.getId());

        assertEquals(3L,
                transferenciaRepository.count());

        verificarSaldos();
    }

    @Test
    void debeOmitirErroresDeLecturaYValidacion() throws Exception {

        String csv =
                "cuentaOrigenId,cuentaDestinoId,importe,claveIdempotencia,descripcion\n"
                        + "1,2,NO_NUMERO,BATCH-ERROR-LECTURA,Error lectura\n"
                        + "1,2,-10.00,BATCH-ERROR-VALIDACION,Error validacion\n"
                        + "1,2,100.00,BATCH-VALIDO,Transferencia valida\n";

        transferenciaCsvReader.setResource(
                new ByteArrayResource(
                        csv.getBytes(StandardCharsets.UTF_8)
                )
        );

        try {

            JobExecution ejecucion = jobLauncherTestUtils.launchJob(
                    parametros("LOTE-ERRORES-CSV")
            );

            assertEquals(
                    BatchStatus.COMPLETED,
                    ejecucion.getStatus()
            );

            StepExecution step = ejecucion
                    .getStepExecutions()
                    .iterator()
                    .next();

            assertEquals(2, step.getReadCount());
            assertEquals(1, step.getReadSkipCount());
            assertEquals(1, step.getProcessSkipCount());
            assertEquals(0, step.getWriteSkipCount());
            assertEquals(1, step.getWriteCount());
            assertEquals(2, step.getSkipCount());

            assertEquals(1L, transferenciaRepository.count());

            assertTrue(
                    transferenciaRepository.existsByClaveIdempotencia(
                            "BATCH-VALIDO"
                    )
            );

            assertFalse(
                    transferenciaRepository.existsByClaveIdempotencia(
                            "BATCH-ERROR-LECTURA"
                    )
            );

            assertFalse(
                    transferenciaRepository.existsByClaveIdempotencia(
                            "BATCH-ERROR-VALIDACION"
                    )
            );

            assertEquals(
                    new BigDecimal("900.00"),
                    cuentaRepository.findById(1L).get().getSaldo()
            );

            assertEquals(
                    new BigDecimal("600.00"),
                    cuentaRepository.findById(2L).get().getSaldo()
            );

        } finally {

            transferenciaCsvReader.setResource(
                    new ClassPathResource("batch/transferencias.csv")
            );
        }
    }
}