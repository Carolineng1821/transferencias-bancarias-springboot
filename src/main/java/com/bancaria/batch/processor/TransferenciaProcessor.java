package com.bancaria.batch.processor;

import com.bancaria.batch.dto.TransferenciaCsv;
import com.bancaria.dto.TransferenciaRequest;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import javax.validation.Validator;
import java.util.Set;

@Component
public class TransferenciaProcessor
        implements ItemProcessor<TransferenciaCsv, TransferenciaRequest> {

    private final Validator validator;

    public TransferenciaProcessor(Validator validator) {
        this.validator = validator;
    }

    @Override
    public TransferenciaRequest process(TransferenciaCsv item) {

        TransferenciaRequest request = new TransferenciaRequest();

        request.setCuentaOrigenId(item.getCuentaOrigenId());
        request.setCuentaDestinoId(item.getCuentaDestinoId());
        request.setImporte(item.getImporte());
        request.setClaveIdempotencia(item.getClaveIdempotencia());
        request.setDescripcion(item.getDescripcion());

        Set<ConstraintViolation<TransferenciaRequest>> errores =
                validator.validate(request);

        if (!errores.isEmpty()) {
            throw new ConstraintViolationException(errores);
        }

        return request;
    }
}