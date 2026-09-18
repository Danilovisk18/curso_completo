package Vulpes.Livro.lacos.exercicio11;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int resultado, soma = 0,fato = 1;

        for(int i = 0; i < 15; i++){
            System.out.print("\nEscreva o valor para achar o fatorial: ");
            int n = sc.nextInt();
            System.out.print("Fatorial de " + n + ": ");
            for(int j = 1; j <= n; j++){
                fato *= j;
                System.out.print(fato + " ");
            }
            soma += fato;
            fato = 1;

            System.out.println();
        }

        System.out.println("Soma total dos fatorais: " + soma);

        sc.close();
    }
}
