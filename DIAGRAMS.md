```mermaid
classDiagram
class BookingService {
-BookingRepository repository
+book(roomId, start, end, now) Booking
+isAvailable(roomId, start, end) boolean
-overlaps(existing, start, end) boolean
}
class BookingRepository {
+save(Booking)
+findByRoom(String) List
}
class Booking {
-String id
-String roomId
-LocalDateTime start
-LocalDateTime end
+duration() Duration
}
BookingService --> BookingRepository
BookingRepository *-- Booking
```

## Диаграмма классов ПР14:

```mermaid
classDiagram
    class BonusCalculator {
        +calculate(EmployeePerformance) double
    }
    class EmployeePerformance {
        -double salary
        -double kpiPercent
        -int rating
        -int years
        +getSalary() double
        +getKpiPercent() double
        +getRating() int
        +getYears() int
    }
    class BonusCalculatorTest {
        +correctTypicalValue()
        +kpiBoundary79_99()
        +kpiBoundary80_00()
        +kpiBoundary80_01()
        +negativeSalaryThrows()
        +kpiAbove100Throws()
        +ratingZeroThrows()
        +yearsNegativeThrows()
        +rating5Gives45PercentBonus()
        +years5Gives10Percent()
        +kpiBoundaryParameterized()
    }
    BonusCalculatorTest --> BonusCalculator : tests
    BonusCalculator --> EmployeePerformance : uses
```

## Activity-диаграмма ПР14 (TDD-цикл):

```mermaid
graph TD
    Start([Начало]) --> Read[Прочитать правило и существующий код]
    Read --> A1[TODO A1: Выделить граничные случаи: 79.99, 80.00, 80.01, 0, 100, отрицательные]
    A1 --> WriteTest[Написать тест]
    WriteTest --> Check{Тест падает ожидаемо?}
    Check -- Нет --> WriteTest
    Check -- Да --> Fix[Исправить минимальный участок реализации]
    Fix --> RunAll[Запустить весь набор тестов]
    RunAll --> AllGreen{Все тесты зелёные?}
    AllGreen -- Да --> End([Завершение])
    AllGreen -- Нет --> AddCase[Добавить следующий случай]
    AddCase --> WriteTest
```

## ПР15:

```mermaid
classDiagram
    class NotificationService {
        -ChannelFactory factory
        +notify(NotificationRequest) NotificationResult
    }
    class ChannelFactory {
        +get(ChannelType) NotificationChannel
    }
    class NotificationChannel {
        <<interface>>
        +getType() ChannelType
        +supports(NotificationRequest) boolean
        +send(NotificationRequest) NotificationResult
    }
    class EmailChannel
    class SmsChannel
    class InternalChannel
    class NotificationRequest {
        +int MAX_MESSAGE_LENGTH
        -ChannelType type
        -String recipient
        -String message
    }
    NotificationService --> ChannelFactory
    ChannelFactory --> NotificationChannel
    NotificationChannel <|.. EmailChannel
    NotificationChannel <|.. SmsChannel
    NotificationChannel <|.. InternalChannel
    NotificationService --> NotificationRequest
```

```mermaid
graph TD
    Start([Начало]) --> Req[Получить NotificationRequest]
    Req --> A1[TODO A1: Проверить recipient не пуст, message 1..45 символов]
    A1 --> Pick[Выбрать NotificationChannel через ChannelFactory]
    Pick --> Sup{Канал поддерживает адресата?}
    Sup -- Да --> Send[Отправить через общий интерфейс]
    Sup -- Нет --> Err[Вернуть ошибку валидации]
    Send --> Res[Зафиксировать NotificationResult]
    Res --> End([Завершение])
    Err --> End
```

## ПР16:

```mermaid
classDiagram
    class BatchProcessor {
        -ExecutorService executor
        -DocumentProcessor processor
        +processAll(List~Document~) BatchResult
        +isShutdown() boolean
    }
    class DocumentProcessor {
        +int MIN_DOCUMENT_LENGTH
        +process(Document) ProcessingResult
    }
    class BatchResult {
        -AtomicInteger successCount
        -ConcurrentHashMap errors
        +registerSuccess()
        +registerError(String, String)
        +getSuccessCount() int
        +getErrorCount() int
    }
    class Document {
        -String id
        -String content
        +getLength() int
    }
    class ProcessingResult {
        -String documentId
        -boolean success
        -String message
    }
    BatchProcessor --> DocumentProcessor : uses
    BatchProcessor --> BatchResult : returns
    DocumentProcessor --> Document : processes
    DocumentProcessor --> ProcessingResult : returns
```

```mermaid
graph TD
    Start(["Начало"]) --> Get["Получить список документов"]
    Get --> Pool["Создать фиксированный пул 1..8"]
    Pool --> A1["TODO A1: Создать Callable для каждого документа"]
    A1 --> Submit["Отправить задачи в ExecutorService"]
    Submit --> Futures["Получить результаты Future"]
    Futures --> Loop{"Задача завершилась успешно?"}
    Loop -->|"Да"| Reg["Безопасно обновить агрегаты: successCount.incrementAndGet()"]
    Loop -->|"Нет"| Err["Зафиксировать ошибку конкретного документа: errors.put"]
    Reg --> More{"Ещё результаты?"}
    Err --> More
    More -->|"Да"| Futures
    More -->|"Нет"| Shutdown["Закрыть пул в finally: executor.shutdown()"]
    Shutdown --> End(["Завершение"])
```