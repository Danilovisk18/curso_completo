package Vulpes.Curso.Modulo05.Exercicio02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("-programa para verificar se é ímpar ou par-".toUpperCase());
        System.out.print("Digite um valor qualquer: ");
        int numero = sc.nextInt();

        if(numero%2 == 0){
            System.out.printf("O número %d é par.",numero);
        }else{
            System.out.printf("O número %d é ímpar.",numero);
        }

        sc.close();
    }
}
