package com.bancaria.batch.processor;

import com.bancaria.batch.dto.TransferenciaCsv;
import com.bancaria.dto.TransferenciaRequest;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.validation.ConstraintViolationException;
import javax.validation.Validation;
import javax.validation.ValidatorFactory;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TransferenciaProcessorTest {

    private ValidatorFactory factory;
    private TransferenciaProcessor processor;
    private TransferenciaCsv csv;

    @BeforeEach
    void configurar() {

        factory = Validation.buildDefaultValidatorFactory();

        processor = new TransferenciaProcessor(
                factory.getValidator());

        csv = new TransferenciaCsv();

        csv.setCuentaOrigenId(1L);
        csv.setCuentaDestinoId(2L);
        csv.setImporte(new BigDecimal("100.00"));
        csv.setClaveIdempotencia("BATCH-TEST-001");
        csv.setDescripcion("Prueba unitaria");
    }

    @AfterEach
    void cerrar() {
        factory.close();
    }

    @Test
    void debeConvertirRegistroValido() {

        TransferenciaRequest resultado =
                processor.process(csv);

        assertNotNull(resultado);

        assertEquals(csv.getCuentaOrigenId(),
                resultado.getCuentaOrigenId());

        assertEquals(csv.getCuentaDestinoId(),
                resultado.getCuentaDestinoId());

        assertEquals(csv.getImporte(),
                resultado.getImporte());

        assertEquals(csv.getClaveIdempotencia(),
                resultado.getClaveIdempotencia());

        assertEquals(csv.getDescripcion(),
                resultado.getDescripcion());
    }

    @Test
    void debeRechazarImporteNegativo() {

        csv.setImporte(new BigDecimal("-100.00"));

        assertThrows(ConstraintViolationException.class,
                () -> processor.process(csv));
    }

    @Test
    void debeRechazarImporteCero() {

        csv.setImporte(BigDecimal.ZERO);

        assertThrows(ConstraintViolationException.class,
                () -> processor.process(csv));
    }

    @Test
    void debeRechazarImporteNulo() {

        csv.setImporte(null);

        assertThrows(ConstraintViolationException.class,
                () -> processor.process(csv));
    }

    @Test
    void debeRechazarCuentaOrigenNula() {

        csv.setCuentaOrigenId(null);

        assertThrows(ConstraintViolationException.class,
                () -> processor.process(csv));
    }

    @Test
    void debeRechazarClaveVacia() {

        csv.setClaveIdempotencia("");

        assertThrows(ConstraintViolationException.class,
                () -> processor.process(csv));
    }

    @Test
    void debeRechazarImporteConTresDecimales() {

        csv.setImporte(new BigDecimal("100.123"));

        assertThrows(ConstraintViolationException.class,
                () -> processor.process(csv));
    }
}