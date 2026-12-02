package com.bancaria.batch.controller;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/batch/transferencias")
public class TransferenciaBatchController {

    private final JobLauncher jobLauncher;
    private final Job transferenciaJob;

    public TransferenciaBatchController(
            JobLauncher jobLauncher,
            @Qualifier("transferenciaJob") Job transferenciaJob) {

        this.jobLauncher = jobLauncher;
        this.transferenciaJob = transferenciaJob;
    }

    @PostMapping("/ejecutar")
    public synchronized ResponseEntity<Map<String, Object>> ejecutar(
            @RequestParam String lote) {

        Map<String, Object> respuesta = new LinkedHashMap<>();

        if (lote.trim().isEmpty() || lote.length() > 100) {
            respuesta.put("mensaje", "Identificador de lote invalido");
            return ResponseEntity.badRequest().body(respuesta);
        }

        try {

            JobParameters parametros = new JobParametersBuilder()
                    .addString("lote", lote)
                    .toJobParameters();

            JobExecution ejecucion =
                    jobLauncher.run(transferenciaJob, parametros);

            int leidos = 0;
            int escritos = 0;
            int omitidos = 0;

            for (StepExecution step : ejecucion.getStepExecutions()) {
                leidos += step.getReadCount();
                escritos += step.getWriteCount();
                omitidos += step.getSkipCount();
            }

            respuesta.put("ejecucionId", ejecucion.getId());
            respuesta.put("lote", lote);
            respuesta.put("job", ejecucion.getJobInstance().getJobName());
            respuesta.put("estado", ejecucion.getStatus().name());
            respuesta.put("leidos", leidos);
            respuesta.put("escritos", escritos);
            respuesta.put("omitidos", omitidos);

            if (ejecucion.getStatus() != BatchStatus.COMPLETED) {
                return ResponseEntity
                        .status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(respuesta);
            }

            return ResponseEntity.ok(respuesta);

        } catch (JobExecutionAlreadyRunningException |
                 JobInstanceAlreadyCompleteException |
                 JobRestartException e) {

            respuesta.put("mensaje",
                    "El lote no puede ejecutarse en su estado actual");

            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(respuesta);

        } catch (JobParametersInvalidException e) {

            respuesta.put("mensaje", "Parametros del lote invalidos");

            return ResponseEntity.badRequest().body(respuesta);
        }
    }
}