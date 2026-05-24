package Vulpes.Curso.Modulo04.Exercicio03;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Exercício para calcular o raio de um círculo
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double raio,pi = 3.14159;

        double x1 = sc.nextDouble();
        raio = pi * Math.pow(x1,2);
        System.out.printf("A = %.4f%n",raio);

        double x2 = sc.nextDouble();
        raio = pi * Math.pow(x2,2);
        System.out.printf("A = %.4f%n", raio);

        double x3 = sc.nextDouble();
        raio = pi * Math.pow(x3,2);
        System.out.printf("A = %.4f%n", raio);

        sc.close();
    }
}
