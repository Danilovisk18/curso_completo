package Vulpes.Curso.Modulo05.Exercicio07;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("-Programa para encontrar quadrante-".toUpperCase());
        System.out.print("Informe o valor de X: ");
        double x = sc.nextDouble();
        System.out.print("Informe o valor de Y: ");
        double y = sc.nextDouble();

        if(x == 0 && y == 0){
            System.out.println("Origem.");
        }else if(x > 0 && y > 0){
            System.out.println("Quadrante 1.");
        }else if(x < 0 && y > 0){
            System.out.println("Quadrante 2.");
        }else if(x < 0 && y < 0){
            System.out.println("Quadrante 3.");
        }else if(x > 0 && y < 0){
            System.out.println("Quadrante 4.");
        }

        sc.close();
    }
}
