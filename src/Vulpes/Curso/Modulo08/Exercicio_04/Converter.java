package Vulpes.Curso.Modulo08.Exercicio_04;

import java.util.Locale;
import java.util.Scanner;

import util.Moeda.Dolar;
public class Converter {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos dólares gostaria de converter?: ");
        double real = sc.nextDouble();
        System.out.print("Qual é o valor atual do dólar?: ");
        double dolar = sc.nextDouble();
        double convertido = real * dolar;
        convertido += convertido * Dolar.IOS /100;

        System.out.printf("O valor de %.2f$ fornecido em real é %.2fR$%n", real, convertido);
        System.out.printf("O valor de %.2f$ atualmente em real é %.2fR$",real,Dolar.CurrentConverter(real));

        sc.close();
    }
}
