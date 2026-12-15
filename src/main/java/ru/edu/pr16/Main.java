package ru.edu.pr16;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Document> docs = new ArrayList<>();
        docs.add(new Document("d1", "Этот документ достаточно длинный, чтобы пройти проверку длины в сорок пять символов."));
        docs.add(new Document("d2", "Этот документ тоже длинный, значит пройдет валидацию по варианту восемь."));
        docs.add(new Document("d3", "Короткий")); // ошибка: меньше 45
        docs.add(new Document("d4", null));         // ошибка: пустой
        docs.add(new Document("d5", "Еще один нормальный документ, длина которого превышает сорок пять символов."));

        BatchProcessor processor = new BatchProcessor(3, new DocumentProcessor());
        BatchResult result = processor.processAll(docs);

        System.out.println("Успешно: " + result.getSuccessCount());
        System.out.println("Ошибок: " + result.getErrorCount());
        System.out.println("Всего: " + result.getTotalProcessed());
        System.out.println("Ошибки:");
        result.getErrors().forEach((id, msg) -> System.out.println("  " + id + " -> " + msg));
        System.out.println("Пул закрыт: " + processor.isShutdown());
    }
}