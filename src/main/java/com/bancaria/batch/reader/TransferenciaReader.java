package com.bancaria.batch.reader;

import com.bancaria.batch.dto.TransferenciaCsv;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class TransferenciaReader {

    @Bean
    public FlatFileItemReader<TransferenciaCsv> transferenciaCsvReader() {

        return new FlatFileItemReaderBuilder<TransferenciaCsv>()
                .name("transferenciaCsvReader")
                .resource(new ClassPathResource("batch/transferencias.csv"))
                .encoding("UTF-8")
                .linesToSkip(1)
                .delimited()
                .delimiter(",")
                .names(
                        "cuentaOrigenId",
                        "cuentaDestinoId",
                        "importe",
                        "claveIdempotencia",
                        "descripcion"
                )
                .targetType(TransferenciaCsv.class)
                .build();
    }
}
