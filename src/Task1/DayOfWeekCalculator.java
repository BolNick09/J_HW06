package Task1;

import java.time.LocalDate;

@FunctionalInterface
public interface DayOfWeekCalculator
{
    String getDayOfWeekName(LocalDate date);
}