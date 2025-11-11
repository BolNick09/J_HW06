import Task1.DateOperations;
import Task2.FractionOperations;
import Task3.NumberOperations;
import Task4.ArrayOperations;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args)
    {
        // Задание 1
        testDateOperations();
        // Задание 2
        testFractionOperations();

        // Задание 3
        testNumberOperations();

        // Задание 4
        testArrayOperations();
    }

    private static void testDateOperations()
    {
        System.out.println("ЗАДАНИЕ 1: ОПЕРАЦИИ С ДАТАМИ");

        // Проверка високосного года
        int year = 2024;
        System.out.println(year + " год високосный: " + DateOperations.LEAP_YEAR_CHECKER.isLeapYear(year));

        // Подсчет дней между датами
        LocalDate date1 = LocalDate.of(2024, 1, 1);
        LocalDate date2 = LocalDate.of(2024, 12, 31);
        System.out.println("Дней между " + date1 + " и " + date2 + ": " +
                DateOperations.DAYS_BETWEEN_CALCULATOR.calculateDaysBetween(date1, date2));

        // Подсчет полных недель
        System.out.println("Полных недель между " + date1 + " и " + date2 + ": " +
                DateOperations.FULL_WEEKS_CALCULATOR.calculateFullWeeks(date1, date2));

        // День недели для конкретной даты
        LocalDate moonLanding = LocalDate.of(1969, 7, 20);
        System.out.println(moonLanding.format(DateTimeFormatter.ofPattern("d MMMM yyyy")) +
                " — " + DateOperations.DAY_OF_WEEK_CALCULATOR.getDayOfWeekName(moonLanding));

        System.out.println();
    }

    private static void testFractionOperations()
    {
        System.out.println("ЗАДАНИЕ 2: ОПЕРАЦИИ С ДРОБЯМИ");

        int num1 = 1, den1 = 2; // 1/2
        int num2 = 1, den2 = 3; // 1/3

        System.out.println("Дроби: " + num1 + "/" + den1 + " и " + num2 + "/" + den2);
        System.out.println("Сумма: " + FractionOperations.FRACTION_ADDER.add(num1, den1, num2, den2));
        System.out.println("Разность: " + FractionOperations.FRACTION_SUBTRACTOR.subtract(num1, den1, num2, den2));
        System.out.println("Произведение: " + FractionOperations.FRACTION_MULTIPLIER.multiply(num1, den1, num2, den2));
        System.out.println("Деление: " + FractionOperations.FRACTION_DIVIDER.divide(num1, den1, num2, den2));

        System.out.println();
    }

    private static void testNumberOperations()
    {
        System.out.println("ЗАДАНИЕ 3: ОПЕРАЦИИ С ЧИСЛАМИ");

        int a = 10, b = 25, c = 5, d = 30;
        System.out.println("Числа: " + a + ", " + b + ", " + c + ", " + d);
        System.out.println("Максимум: " +
                NumberOperations.MAX_OF_FOUR.apply(a, b, c, d));
        System.out.println("Минимум: " +
                NumberOperations.MIN_OF_FOUR.apply(a, b, c, d));

        System.out.println();
    }

    private static void testArrayOperations()
    {
        System.out.println("ЗАДАНИЕ 4: ОПЕРАЦИИ С МАССИВАМИ");

        int[] numbers = {-5, -2, 0, 3, 5, 7, 10, 15, 20};
        System.out.println("Массив: " + java.util.Arrays.toString(numbers));

        // Сумма чисел равных 5
        System.out.println("Сумма чисел равных 5: " + ArrayOperations.sumByCondition(numbers, ArrayOperations.EQUALS_TO));

        // Сумма чисел не в диапазоне от 0 до 10
        System.out.println("Сумма чисел не в диапазоне от 0 до 10: " +
                ArrayOperations.sumByCondition(numbers, ArrayOperations.notInRange(0, 10)));

        // Сумма положительных чисел
        System.out.println("Сумма положительных чисел: " + ArrayOperations.sumByCondition(numbers, ArrayOperations.IS_POSITIVE));

        // Сумма отрицательных чисел
        System.out.println("Сумма отрицательных чисел: " + ArrayOperations.sumByCondition(numbers, ArrayOperations.IS_NEGATIVE));

        // Лямбда как параметр метода (проверка на четность)
        int sumEven = ArrayOperations.sumByCondition(numbers, n -> n % 2 == 0);
        System.out.println("Сумма четных чисел: " + sumEven);
    }
}