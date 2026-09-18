package Vulpes.Livro.lacos.exercicio12;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma = 0;
        double media;

        for(int i = 0; i < 10; i++){
            System.out.print("Digite o " + (i + 1) + "º valor: ");
            int n = sc.nextInt();
            soma += n;
        }
        media = (double)soma/10;

        System.out.println("A soma dos valores é: " + soma);
        System.out.println("A média dos valores é: " + media);


        sc.close();
    }
}
