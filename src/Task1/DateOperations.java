package Task1;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DateOperations
{

    // Проверка является ли год високосным
    public static final LeapYearChecker LEAP_YEAR_CHECKER =     //Использовал именование констант, чтобы не запутаться
                     year -> (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

    // Подсчет количества дней между двумя датами
    public static final DaysBetweenCalculator DAYS_BETWEEN_CALCULATOR =
            (date1, date2) -> Math.abs(ChronoUnit.DAYS.between(date1, date2));

    // Подсчёт количества полных недель между двумя датами
    public static final FullWeeksCalculator FULL_WEEKS_CALCULATOR =
            (date1, date2) -> Math.abs(ChronoUnit.WEEKS.between(date1, date2));

    // Подсчет дня недели по полученной дате
    public static final DayOfWeekCalculator DAY_OF_WEEK_CALCULATOR =
            date ->
            {
                DayOfWeek dayOfWeek = date.getDayOfWeek();
                String[] days = {"Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота", "Воскресенье"};
                return days[dayOfWeek.getValue() - 1];
            };
}