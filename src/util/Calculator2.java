package util;

public class Calculator2 {
    public static final double PI = 3.14159;

    public static double circumference(double raio){
        return 2.0 * PI * raio;
    }

    public static double volume(double raio){
        double r = Math.pow(raio, 3);
        return 4.0 * PI * r / 3.0;
    }
}
