package Task1;


import java.time.LocalDate;

@FunctionalInterface
public interface FullWeeksCalculator
{
    long calculateFullWeeks(LocalDate date1, LocalDate date2);
}