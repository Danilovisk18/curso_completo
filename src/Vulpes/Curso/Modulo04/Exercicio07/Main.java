package Vulpes.Curso.Modulo04.Exercicio07;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Exercício com ponto flutuante
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double pi = 3.14159;

        //Área de um triângulo retângulo
        double tri = a * c / 2;
        System.out.printf("TRIÂNGULO: %.3f%n",tri);

        //Área de um círculo
        double circo = pi * Math.pow(c,2);
        System.out.printf("CIRCULO: %.3f%n",circo);

        //Área de trapézio
        double trap = (a + b) * c / 2;
        System.out.printf("TRAPÉZIO: %.3f%n",trap);

        //Área de um quadrado
        double quad = Math.pow(b,2);
        System.out.printf("QUADRADO: %.3f%n",quad);

        //Área de um retângulo
        double ret = a * b;
        System.out.printf("RETÂNGULO: %.3f%n",ret);

        a = 12.7;
        b = 10.4;
        c = 15.2;

        System.out.println();
        tri = a * c / 2;
        System.out.printf("TRIÂNGULO: %.3f%n",tri);
        circo = pi * Math.pow(c,2);
        System.out.printf("CIRCULO: %.3f%n",circo);
        trap = (a + b) * c / 2;
        System.out.printf("TRAPÉZIO: %.3f%n",trap);
        quad = Math.pow(b,2);
        System.out.printf("QUADRADO: %.3f%n",quad);
        ret = a * b;
        System.out.printf("RETÂNGULO: %.3f%n",ret);

        sc.close();
    }
}
