package Task4;


import java.util.Arrays;

public class ArrayOperations
{

    // Метод для подсчета суммы элементов массива по условию
    public static int sumByCondition(int[] array, NumberCondition condition)
    {
        return Arrays.stream(array)
                .filter(condition::test)
                .sum();
    }

    // Проверка на равенство конкретному числу
    public static final NumberCondition EQUALS_TO =
            number -> number == 5; // пример конкретного числа

    // Число не находится в диапазоне от A до B
    public static NumberCondition notInRange(int a, int b) {
        return number -> number < a || number > b;
    }

    // Проверка на положительность числа
    public static final NumberCondition IS_POSITIVE =
            number -> number > 0;

    // Проверка на отрицательность числа
    public static final NumberCondition IS_NEGATIVE =
            number -> number < 0;


}