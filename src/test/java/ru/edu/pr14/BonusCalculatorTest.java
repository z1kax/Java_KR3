package ru.edu.pr14;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class BonusCalculatorTest {

    private final BonusCalculator calc = new BonusCalculator();

    @Test
    void correctTypicalValue() {
        // Arrange
        var p = new EmployeePerformance(100000, 90, 5, 6);
        // Act
        double result = calc.calculate(p);
        // Assert: 10000 * 1.2 * (1 + 0.45 + 0.10) = 10000 * 1.2 * 1.55 = 18600
        assertEquals(18600.0, result, 0.01);
    }

    @Test
    void kpiBoundary79_99() {
        var p = new EmployeePerformance(100000, 79.99, 1, 0);
        assertEquals(10000.0, calc.calculate(p), 0.01); // коэффициент 1.0
    }

    @Test
    void kpiBoundary80_00() {
        var p = new EmployeePerformance(100000, 80.00, 1, 0);
        assertEquals(12000.0, calc.calculate(p), 0.01); // коэффициент 1.2
    }

    @Test
    void kpiBoundary80_01() {
        var p = new EmployeePerformance(100000, 80.01, 1, 0);
        assertEquals(12000.0, calc.calculate(p), 0.01);
    }

    @Test
    void negativeSalaryThrows() {
        var p = new EmployeePerformance(-1, 50, 3, 1);
        assertThrows(IllegalArgumentException.class, () -> calc.calculate(p));
    }

    @Test
    void kpiAbove100Throws() {
        var p = new EmployeePerformance(100000, 101, 3, 1);
        assertThrows(IllegalArgumentException.class, () -> calc.calculate(p));
    }

    @Test
    void ratingZeroThrows() {
        var p = new EmployeePerformance(100000, 50, 0, 1);
        assertThrows(IllegalArgumentException.class, () -> calc.calculate(p));
    }

    @Test
    void yearsNegativeThrows() {
        var p = new EmployeePerformance(100000, 50, 3, -1);
        assertThrows(IllegalArgumentException.class, () -> calc.calculate(p));
    }

    @Test
    void rating5Gives45PercentBonus() {
        var p = new EmployeePerformance(100000, 50, 5, 0);
        // 10000 * 1.0 * 1.45 = 14500
        assertEquals(14500.0, calc.calculate(p), 0.01);
    }

    @Test
    void years5Gives10Percent() {
        var p = new EmployeePerformance(100000, 50, 1, 5);
        assertEquals(11000.0, calc.calculate(p), 0.01);
    }

    @ParameterizedTest
    @CsvSource({
            "79.99, 10000.0",
            "80.00, 12000.0",
            "80.01, 12000.0"
    })
    void kpiBoundaryParameterized(double kpi, double expected) {
        var p = new EmployeePerformance(100000, kpi, 1, 0);
        assertEquals(expected, calc.calculate(p), 0.01);
    }
}