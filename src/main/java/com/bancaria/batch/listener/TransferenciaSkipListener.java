package com.bancaria.batch.listener;

import com.bancaria.batch.dto.TransferenciaCsv;
import com.bancaria.dto.TransferenciaRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.SkipListener;
import org.springframework.stereotype.Component;

@Component
public class TransferenciaSkipListener
        implements SkipListener<TransferenciaCsv, TransferenciaRequest> {

    private static final Logger log =
            LoggerFactory.getLogger(TransferenciaSkipListener.class);

    @Override
    public void onSkipInRead(Throwable t) {
        log.warn("Error de lectura CSV. Causa: {}",
                t.getClass().getSimpleName());
    }

    @Override
    public void onSkipInProcess(TransferenciaCsv item, Throwable t) {
        log.warn("Registro invalido. Referencia: {}. Causa: {}",
                item.getClaveIdempotencia(),
                t.getClass().getSimpleName());
    }

    @Override
    public void onSkipInWrite(TransferenciaRequest item, Throwable t) {
        log.warn("Transferencia rechazada. Referencia: {}. Causa: {}",
                item.getClaveIdempotencia(),
                t.getClass().getSimpleName());
    }
}