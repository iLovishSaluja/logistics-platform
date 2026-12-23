
package com.lovish.logistic.platform.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.IntStream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

import com.lovish.logistic.platform.entity.InvoiceSequence;

class InvoiceNumberServiceImplTest {

    private MongoTemplate mongoTemplate;
    private InvoiceNumberServiceImpl invoiceNumberService;

    @BeforeEach
    void setUp() {
        mongoTemplate = org.mockito.Mockito.mock(MongoTemplate.class);
        invoiceNumberService = new InvoiceNumberServiceImpl(mongoTemplate);
    }

    @Test
    void shouldGenerateFirstInvoiceNumber() {

        when(mongoTemplate.findAndModify(
                any(Query.class),
                any(Update.class),
                any(FindAndModifyOptions.class),
                eq(InvoiceSequence.class)
        )).thenReturn(new InvoiceSequence("2026", 1));

        String invoiceNumber = invoiceNumberService.generateInvoiceNumber(2026);

        assertEquals("INV-2026-000001", invoiceNumber);
    }

    @Test
    void shouldGenerateSequentialInvoiceNumbers() {

        when(mongoTemplate.findAndModify(
                any(Query.class),
                any(Update.class),
                any(FindAndModifyOptions.class),
                eq(InvoiceSequence.class)
        ))
        .thenReturn(new InvoiceSequence("2026", 1))
        .thenReturn(new InvoiceSequence("2026", 2))
        .thenReturn(new InvoiceSequence("2026", 3));

        assertEquals(
                "INV-2026-000001",
                invoiceNumberService.generateInvoiceNumber(2026)
        );

        assertEquals(
                "INV-2026-000002",
                invoiceNumberService.generateInvoiceNumber(2026)
        );

        assertEquals(
                "INV-2026-000003",
                invoiceNumberService.generateInvoiceNumber(2026)
        );

        verify(mongoTemplate, times(3)).findAndModify(
                any(Query.class),
                any(Update.class),
                any(FindAndModifyOptions.class),
                eq(InvoiceSequence.class)
        );
    }

    @Test
    void shouldGenerateSeparateSequencesForDifferentYears() {

        when(mongoTemplate.findAndModify(
                any(Query.class),
                any(Update.class),
                any(FindAndModifyOptions.class),
                eq(InvoiceSequence.class)
        ))
        .thenReturn(new InvoiceSequence("2026", 125))
        .thenReturn(new InvoiceSequence("2027", 1));

        assertEquals(
                "INV-2026-000125",
                invoiceNumberService.generateInvoiceNumber(2026)
        );

        assertEquals(
                "INV-2027-000001",
                invoiceNumberService.generateInvoiceNumber(2027)
        );
    }

    @Test
    void shouldRecoverWhenFirstSequenceInsertHasDuplicateKey() {

        when(mongoTemplate.findAndModify(
                any(Query.class),
                any(Update.class),
                any(FindAndModifyOptions.class),
                eq(InvoiceSequence.class)
        ))
        .thenThrow(new DuplicateKeyException("Concurrent insert"))
        .thenReturn(new InvoiceSequence("2026", 1));

        String invoiceNumber = invoiceNumberService.generateInvoiceNumber(2026);

        assertEquals("INV-2026-000001", invoiceNumber);

        verify(mongoTemplate, times(2)).findAndModify(
                any(Query.class),
                any(Update.class),
                any(FindAndModifyOptions.class),
                eq(InvoiceSequence.class)
        );
    }

    @Test
    void shouldFailWhenSequenceCannotBeGenerated() {

        when(mongoTemplate.findAndModify(
                any(Query.class),
                any(Update.class),
                any(FindAndModifyOptions.class),
                eq(InvoiceSequence.class)
        )).thenReturn(null);

        assertThrows(
                IllegalStateException.class,
                () -> invoiceNumberService.generateInvoiceNumber(2026)
        );
    }

    @Test
    void shouldGenerateUniqueNumbersForConcurrentRequests() throws Exception {

        int numberOfRequests = 100;

        AtomicLong databaseSequence = new AtomicLong(0);

        /*
         * Simulate MongoDB's atomic $inc operation.
         * Each invocation receives a distinct incremented value.
         */
        when(mongoTemplate.findAndModify(
                any(Query.class),
                any(Update.class),
                any(FindAndModifyOptions.class),
                eq(InvoiceSequence.class)
        )).thenAnswer(invocation -> {

            long nextValue = databaseSequence.incrementAndGet();

            return new InvoiceSequence("2026", nextValue);
        });

        Set<String> generatedNumbers = ConcurrentHashMap.newKeySet();

        ExecutorService executor = Executors.newFixedThreadPool(10);

        try {

            Future<?>[] futures = IntStream.range(0, numberOfRequests)
                    .mapToObj(i -> executor.submit(() -> {

                        String invoiceNumber =
                                invoiceNumberService.generateInvoiceNumber(2026);

                        generatedNumbers.add(invoiceNumber);

                    }))
                    .toArray(Future[]::new);

            for (Future<?> future : futures) {
                future.get();
            }

        } finally {
            executor.shutdown();
        }

        assertEquals(numberOfRequests, generatedNumbers.size());
        assertEquals(numberOfRequests, databaseSequence.get());

        assertNotNull(generatedNumbers);

        assertEquals(
                "INV-2026-000001",
                generatedNumbers.contains("INV-2026-000001")
                        ? "INV-2026-000001"
                        : null
        );

        assertEquals(
                "INV-2026-000100",
                generatedNumbers.contains("INV-2026-000100")
                        ? "INV-2026-000100"
                        : null
        );
    }
}
