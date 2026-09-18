package Vulpes.Curso.Modulo06.Exercicio10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("-programa para calcular linha, quadrado e cubo-".toUpperCase());
        System.out.print("Insira o tamanho do laço: ");
        int n = sc.nextInt();

        for(int i = 1;i <= n;i++){
            double quad = Math.pow(i, 2);
            double cub = Math.pow(i, 3);
            System.out.printf("Linha: %d - Quadrado: %d - Cubo: %d%n",i,(int)quad,(int)cub);
        }

        sc.close();
    }
}
