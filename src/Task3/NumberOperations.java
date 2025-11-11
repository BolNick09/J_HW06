package Task3;

public class NumberOperations
{

    // Максимум из четырёх чисел
    public static final QuadFunction<Integer, Integer, Integer, Integer, Integer> MAX_OF_FOUR =
            (a, b, c, d) -> Math.max(Math.max(a, b), Math.max(c, d));

    // Минимум из четырёх чисел
    public static final QuadFunction<Integer, Integer, Integer, Integer, Integer> MIN_OF_FOUR =
            (a, b, c, d) -> Math.min(Math.min(a, b), Math.min(c, d));


}