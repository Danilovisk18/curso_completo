package Vulpes.Curso.Modulo06.Exercicio04.Entities;

import java.util.Scanner;

public class ColetandoValor {
    public static int valor(Scanner sc){
    int num = -1;

    while(num < 1 || num > 1000){
        System.out.print("Informe um valor entre 1 e 1000: ");
        num = sc.nextInt();

        if(num < 1 || num > 1000){
            System.out.println("Tente de novo (Valor entre 1 e 1000): ");
            num = sc.nextInt();
        }else{
            break;
        }
    }
    return num;
    }
}
