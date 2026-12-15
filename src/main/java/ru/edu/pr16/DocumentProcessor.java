package ru.edu.pr16;

public class DocumentProcessor {

    // Вариант 8: документ ошибочный, если текст короче 45 символов
    public static final int MIN_DOCUMENT_LENGTH = 45;

    public ProcessingResult process(Document document) {
        if (document == null) {
            return ProcessingResult.error("null", "Документ не передан");
        }
        if (document.getContent() == null || document.getContent().isBlank()) {
            return ProcessingResult.error(document.getId(), "Пустой текст");
        }
        if (document.getLength() < MIN_DOCUMENT_LENGTH) {
            return ProcessingResult.error(document.getId(),
                    "Текст короче " + MIN_DOCUMENT_LENGTH + " символов (Вариант 8)");
        }
        return ProcessingResult.ok(document.getId());
    }
}