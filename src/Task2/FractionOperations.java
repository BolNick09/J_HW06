package Task2;

public class FractionOperations
{

    // Сумма двух дробей
    public static final FractionAdder FRACTION_ADDER =
            (a, b, c, d) ->
            {
                int numerator = a * d + b * c;
                int denominator = b * d;
                return simplifyFraction(numerator, denominator);
            };

    // Разница двух дробей
    public static final FractionSubtractor FRACTION_SUBTRACTOR =
            (a, b, c, d) ->
            {
                int numerator = a * d - b * c;
                int denominator = b * d;
                return simplifyFraction(numerator, denominator);
            };

    // Произведение двух дробей
    public static final FractionMultiplier FRACTION_MULTIPLIER =
            (a, b, c, d) ->
            {
                int numerator = a * c;
                int denominator = b * d;
                return simplifyFraction(numerator, denominator);
            };

    // Деление двух дробей
    public static final FractionDivider FRACTION_DIVIDER =
            (a, b, c, d) ->
            {
                int numerator = a * d;
                int denominator = b * c;
                return simplifyFraction(numerator, denominator);
            };

    // Вспомогательный метод для упрощения дробей
    private static String simplifyFraction(int numerator, int denominator)
    {
        if (denominator == 0)
            return "Ошибка: деление на ноль";


        int gcd = findGCD(Math.abs(numerator), Math.abs(denominator));
        numerator /= gcd;
        denominator /= gcd;

        if (denominator < 0)
        {
            numerator = -numerator;
            denominator = -denominator;
        }

        if (denominator == 1)
            return String.valueOf(numerator);
        else
            return numerator + "/" + denominator;

    }

    // Нахождение наибольшего общего делителя
    private static int findGCD(int a, int b)
    {
        if (b == 0)
            return a;

        return findGCD(b, a % b);
    }







}