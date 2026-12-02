package com.bancaria.batch.writer;

import com.bancaria.dto.TransferenciaRequest;
import com.bancaria.service.TransferenciaCoordinadorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class TransferenciaWriter
        implements ItemWriter<TransferenciaRequest> {

    private static final Logger log =
            LoggerFactory.getLogger(TransferenciaWriter.class);

    private final TransferenciaCoordinadorService coordinadorService;

    public TransferenciaWriter(
            TransferenciaCoordinadorService coordinadorService) {

        this.coordinadorService = coordinadorService;
    }

    @Override
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void write(
            List<? extends TransferenciaRequest> items) {

        for (TransferenciaRequest request : items) {

            coordinadorService.realizarTransferencia(request);

            log.info(
                    "Transferencia Batch atendida. Referencia: {}",
                    request.getClaveIdempotencia()
            );
        }
    }
}