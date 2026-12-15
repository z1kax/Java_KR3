package ru.edu.pr16;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class BatchProcessor {
    public static final int MIN_POOL_SIZE = 1;
    public static final int MAX_POOL_SIZE = 8;

    private final ExecutorService executor;
    private final DocumentProcessor processor;

    public BatchProcessor(int poolSize, DocumentProcessor processor) {
        if (poolSize < MIN_POOL_SIZE || poolSize > MAX_POOL_SIZE) {
            throw new IllegalArgumentException("Размер пула от 1 до 8");
        }
        if (processor == null) {
            throw new IllegalArgumentException("Процессор не передан");
        }
        this.processor = processor;
        this.executor = Executors.newFixedThreadPool(poolSize);
    }

    public BatchResult processAll(List<Document> documents) {
        if (documents == null) {
            throw new IllegalArgumentException("Список документов не передан");
        }
        BatchResult result = new BatchResult();
        List<Future<ProcessingResult>> futures = new ArrayList<>(documents.size());

        try {
            // TODO A1: создать Callable для каждого документа
            for (Document doc : documents) {
                Callable<ProcessingResult> task = () -> processor.process(doc);
                futures.add(executor.submit(task));
            }

            // Собираем результаты. Ошибка одной задачи не отменяет остальные.
            for (Future<ProcessingResult> future : futures) {
                try {
                    ProcessingResult pr = future.get();
                    if (pr.isSuccess()) {
                        result.registerSuccess();
                    } else {
                        result.registerError(pr.getDocumentId(), pr.getMessage());
                    }
                } catch (ExecutionException e) {
                    // Непредвиденная ошибка задачи - локализуем и продолжаем
                    Throwable cause = e.getCause();
                    result.registerError("unknown", cause == null ? e.getMessage() : cause.getMessage());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    result.registerError("interrupted", "Обработка была прервана");
                    break;
                }
            }
        } finally {
            // Гарантированное закрытие пула
            executor.shutdown();
        }
        return result;
    }

    public boolean isShutdown() {
        return executor.isShutdown();
    }
}