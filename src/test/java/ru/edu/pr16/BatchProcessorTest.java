package ru.edu.pr16;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BatchProcessorTest {

    private Document makeValid(String id) {
        return new Document(id, "a".repeat(45));
    }

    @Test
    void emptyListIsOk() {
        BatchProcessor bp = new BatchProcessor(2, new DocumentProcessor());
        BatchResult res = bp.processAll(Collections.emptyList());
        assertEquals(0, res.getSuccessCount());
        assertEquals(0, res.getErrorCount());
        assertTrue(bp.isShutdown());
    }

    @Test
    void singleValidDocument() {
        BatchProcessor bp = new BatchProcessor(1, new DocumentProcessor());
        BatchResult res = bp.processAll(List.of(makeValid("d1")));
        assertEquals(1, res.getSuccessCount());
        assertEquals(0, res.getErrorCount());
        assertTrue(bp.isShutdown());
    }

    @Test
    void singleInvalidDocumentShort() {
        BatchProcessor bp = new BatchProcessor(1, new DocumentProcessor());
        BatchResult res = bp.processAll(List.of(new Document("d1", "short")));
        assertEquals(0, res.getSuccessCount());
        assertEquals(1, res.getErrorCount());
    }

    @Test
    void mixedDocumentsDeterministic() {
        BatchProcessor bp = new BatchProcessor(4, new DocumentProcessor());
        List<Document> docs = List.of(
                makeValid("d1"),
                new Document("d2", "short"),
                makeValid("d3"),
                new Document("d4", null),
                makeValid("d5")
        );
        BatchResult res = bp.processAll(docs);
        assertEquals(3, res.getSuccessCount());
        assertEquals(2, res.getErrorCount());
        assertEquals(5, res.getTotalProcessed());
    }

    @Test
    void poolSizeZeroThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new BatchProcessor(0, new DocumentProcessor()));
    }

    @Test
    void poolSizeNineThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new BatchProcessor(9, new DocumentProcessor()));
    }

    @Test
    void poolSizeOneIsOk() {
        BatchProcessor bp = new BatchProcessor(1, new DocumentProcessor());
        BatchResult res = bp.processAll(List.of(makeValid("d1")));
        assertEquals(1, res.getSuccessCount());
    }

    @Test
    void poolSizeEightIsOk() {
        BatchProcessor bp = new BatchProcessor(8, new DocumentProcessor());
        BatchResult res = bp.processAll(List.of(makeValid("d1")));
        assertEquals(1, res.getSuccessCount());
    }

    @Test
    void length44IsError() {
        BatchProcessor bp = new BatchProcessor(2, new DocumentProcessor());
        BatchResult res = bp.processAll(List.of(new Document("d1", "a".repeat(44))));
        assertEquals(0, res.getSuccessCount());
        assertEquals(1, res.getErrorCount());
    }

    @Test
    void length45IsOk() {
        BatchProcessor bp = new BatchProcessor(2, new DocumentProcessor());
        BatchResult res = bp.processAll(List.of(new Document("d1", "a".repeat(45))));
        assertEquals(1, res.getSuccessCount());
        assertEquals(0, res.getErrorCount());
    }

    @Test
    void length46IsOk() {
        BatchProcessor bp = new BatchProcessor(2, new DocumentProcessor());
        BatchResult res = bp.processAll(List.of(new Document("d1", "a".repeat(46))));
        assertEquals(1, res.getSuccessCount());
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 4, 8})
    void differentPoolSizes(int poolSize) {
        BatchProcessor bp = new BatchProcessor(poolSize, new DocumentProcessor());
        BatchResult res = bp.processAll(List.of(makeValid("d1"), makeValid("d2")));
        assertEquals(2, res.getSuccessCount());
        assertTrue(bp.isShutdown());
    }

    @Test
    void nullListThrows() {
        BatchProcessor bp = new BatchProcessor(2, new DocumentProcessor());
        assertThrows(IllegalArgumentException.class, () -> bp.processAll(null));
    }
}