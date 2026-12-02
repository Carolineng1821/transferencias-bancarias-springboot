package com.bancaria.batch.config;

import com.bancaria.batch.dto.TransferenciaCsv;
import com.bancaria.batch.processor.TransferenciaProcessor;
import com.bancaria.batch.listener.TransferenciaSkipListener;
import com.bancaria.dto.TransferenciaRequest;

import com.bancaria.exception.RecursoNoEncontradoException;
import com.bancaria.exception.SaldoInsuficienteException;
import com.bancaria.exception.SolicitudInvalidaException;
import com.bancaria.integration.exception.OperacionBancariaRechazadaException;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.FlatFileParseException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.validation.ConstraintViolationException;

@Configuration
public class TransferenciaBatchConfig {

    private final JobBuilderFactory jobBuilderFactory;
    private final StepBuilderFactory stepBuilderFactory;

    public TransferenciaBatchConfig(
            JobBuilderFactory jobBuilderFactory,
            StepBuilderFactory stepBuilderFactory) {

        this.jobBuilderFactory = jobBuilderFactory;
        this.stepBuilderFactory = stepBuilderFactory;
    }

    @Bean
    public Step transferenciaStep(
            FlatFileItemReader<TransferenciaCsv> transferenciaCsvReader,
            TransferenciaProcessor processor,
            ItemWriter<TransferenciaRequest> writer,
            TransferenciaSkipListener skipListener) {

        return stepBuilderFactory
                .get("transferenciaStep")
                .<TransferenciaCsv, TransferenciaRequest>chunk(1)
                .reader(transferenciaCsvReader)
                .processor(processor)
                .writer(writer)
                .faultTolerant()
                .skip(FlatFileParseException.class)
                .skip(ConstraintViolationException.class)
                .skip(RecursoNoEncontradoException.class)
                .skip(SaldoInsuficienteException.class)
                .skip(SolicitudInvalidaException.class)
                .skip(OperacionBancariaRechazadaException.class)
                .skipLimit(10)
                .listener(skipListener)
                .build();
    }

    @Bean
    public Job transferenciaJob(
            @Qualifier("transferenciaStep") Step transferenciaStep) {

        return jobBuilderFactory
                .get("transferenciaJob")
                .start(transferenciaStep)
                .build();
    }
}