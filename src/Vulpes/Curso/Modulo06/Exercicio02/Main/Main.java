package Vulpes.Curso.Modulo06.Exercicio02.Main;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("-programa para achar quadrante sem classe auxiliar-".toUpperCase());
        int x = 1;
        int y = 1;

        while(x !=  0 && y != 0){
            System.out.print("Insira o valor de x: ");
            x = sc.nextInt();
            System.out.print("Insira o valor de y: ");
            y = sc.nextInt();

            if(x > 0 && y > 0){
                System.out.println("Quadrante 1.");
            }else if(x < 0 && y > 0){
                System.out.println("Quadrante 2.");
            }else if(x < 0 && y < 0){
                System.out.println("Quadrante 3.");
            }else if(x > 0 && y < 0){
                System.out.println("Quadrante 4.");
            }
        }

        sc.close();
    }
}
