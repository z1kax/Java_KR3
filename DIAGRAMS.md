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