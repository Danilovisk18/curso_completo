package Vulpes.Curso.Modulo05.Exercicio03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("-programa para verificar se são múltiplos-".toUpperCase());
        System.out.print("Digite um número qualquer: ");
        int numero = sc.nextInt();
        System.out.print("Digite outro valor: ");
        int numero2 = sc.nextInt();

        if(numero%numero2 == 0 || numero2%numero == 0){
            System.out.printf("Os valores %d e %d são múltiplos.",numero,numero2);
        }else{
            System.out.printf("Os valores %d e %d não são múltiplos.",numero,numero2);
        }

        sc.close();
    }
}
