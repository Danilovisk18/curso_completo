package Vulpes.Curso.Modulo06.Exercicio06;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("-programa para calcular média com peso-".toUpperCase());
        System.out.print("Insira o tamanho do laço: ");
        int n = sc.nextInt();
        double media = 0;
        double n1,n2,n3;

        for(int i = 0;i < n;i++){
            System.out.println("Laço " + (i+1) + ":");
            System.out.print("Insira o valor 1: ");
            n1 = sc.nextDouble();
            System.out.print("Insira o valor 2: ");
            n2 = sc.nextDouble();
            System.out.print("Insira o valor 3: ");
            n3 = sc.nextDouble();

            media = (n1 * 2 + n2 * 3 + n3 * 5)/(2 + 3 + 5);
            System.out.printf("Média %d: %.1f%n%n",(i+1),media);
        }



        sc.close();
    }
}
