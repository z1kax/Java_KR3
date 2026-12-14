package ru.edu.pr14;

public class BonusCalculator {

    public static final double KPI_THRESHOLD = 80.0;
    public static final double RATING_5_BONUS = 0.45; // Вариант 8: дополнительный коэффициент 45%
    public static final double RATING_4_BONUS = 0.20;
    public static final double YEARS_5_BONUS = 0.10;
    public static final double YEARS_2_BONUS = 0.05;

    public double calculate(EmployeePerformance p) {
        if (p == null) throw new IllegalArgumentException("Данные не переданы");
        if (p.getSalary() <= 0) throw new IllegalArgumentException("Зарплата должна быть > 0");
        if (p.getKpiPercent() < 0 || p.getKpiPercent() > 100) throw new IllegalArgumentException("KPI от 0 до 100");
        if (p.getRating() < 1 || p.getRating() > 5) throw new IllegalArgumentException("Рейтинг от 1 до 5");
        if (p.getYears() < 0) throw new IllegalArgumentException("Стаж не может быть отрицательным");

        double base = p.getSalary() * 0.1;

        // Граница 80 включительно (исправленный дефект)
        double kpiCoef = p.getKpiPercent() >= KPI_THRESHOLD ? 1.2 : 1.0;

        double ratingBonus = 0.0;
        if (p.getRating() == 5) ratingBonus = RATING_5_BONUS;
        else if (p.getRating() == 4) ratingBonus = RATING_4_BONUS;

        double yearsBonus = 0.0;
        if (p.getYears() >= 5) yearsBonus = YEARS_5_BONUS;
        else if (p.getYears() >= 2) yearsBonus = YEARS_2_BONUS;

        return base * kpiCoef * (1.0 + ratingBonus + yearsBonus);
    }
}