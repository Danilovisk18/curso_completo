package util.Moeda;

public class Dolar {
    public static final double IOS = 6.0;

    public static double CurrentConverter(double valor){
        double convertido = valor * 5.16;
        convertido += convertido * IOS /100;
        return convertido;
    }
}
