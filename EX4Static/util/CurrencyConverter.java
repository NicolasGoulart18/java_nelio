package EX4static.util;

public class CurrencyConverter {

    public static final double IOF = 0.06;

    public static double dollarForReal(double dollarprice, double amount) {
        return dollarprice * amount * (1.0 + IOF);
    }
}