package Vulpes.Curso.Modulo06.Exercicio08;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("-programa para calcular n valores fatoriais-".toUpperCase());
        System.out.print("Insira o tamanho do laço: ");
        int n = sc.nextInt();
        System.out.println("");

        for(int i = 0;i < n;i++){
            System.out.println("Laço " + (i+1) + ":");
            System.out.println("Insira um valor para calcular o fatorial: ");
            int fat = sc.nextInt();
            if(fat == 0){
                System.out.println("Fatorial de 0 é:\n1\n");
            }else{
                int resul = 1;
                System.out.println("Fatorial de " + fat + ":");
                for(int j = 1;j <= fat;j++){
                if(j == fat){
                    resul *= j;
                    System.out.print(j);
                }else{
                    resul *= j;
                    System.out.print(j + " * ");
                }
                }
                System.out.println("\nResultado --> " + resul + "\n");
            }
        }

        sc.close();
    }
}
