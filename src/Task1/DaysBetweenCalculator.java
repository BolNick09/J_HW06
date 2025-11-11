package Task1;

import java.time.LocalDate;

@FunctionalInterface
public interface DaysBetweenCalculator
{
    long calculateDaysBetween(LocalDate date1, LocalDate date2);
}
