package com.bancaria.batch.reader;

import com.bancaria.batch.dto.TransferenciaCsv;
import org.junit.jupiter.api.Test;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.batch.item.file.FlatFileItemReader;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TransferenciaReaderTest {

    @Test
    void debeLeerCorrectamenteArchivoCsv() throws Exception {

        TransferenciaReader configuracion =
                new TransferenciaReader();

        FlatFileItemReader<TransferenciaCsv> reader =
                configuracion.transferenciaCsvReader();

        reader.afterPropertiesSet();
        reader.open(new ExecutionContext());

        try {

            TransferenciaCsv primero = reader.read();

            assertNotNull(primero);
            assertEquals(Long.valueOf(1), primero.getCuentaOrigenId());
            assertEquals(Long.valueOf(2), primero.getCuentaDestinoId());
            assertEquals(new BigDecimal("100.00"), primero.getImporte());
            assertEquals("BATCH-001", primero.getClaveIdempotencia());
            assertEquals("Pago de servicios", primero.getDescripcion());

            TransferenciaCsv segundo = reader.read();

            assertNotNull(segundo);
            assertEquals("BATCH-002", segundo.getClaveIdempotencia());
            assertEquals(new BigDecimal("50.00"), segundo.getImporte());

            TransferenciaCsv tercero = reader.read();

            assertNotNull(tercero);
            assertEquals("BATCH-003", tercero.getClaveIdempotencia());
            assertEquals(new BigDecimal("25.00"), tercero.getImporte());

            assertNull(reader.read());

        } finally {
            reader.close();
        }
    }
}