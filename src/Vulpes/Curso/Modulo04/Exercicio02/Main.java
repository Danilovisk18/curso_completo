package Vulpes.Curso.Modulo04.Exercicio02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //Exercício para ler dois valores
        Scanner sc = new Scanner(System.in);
        int x,y;

        System.out.println("Insira o valor de x: ");
        x = sc.nextInt();
        System.out.println("Insira o valor de y: ");
        y = sc.nextInt();

        System.out.println("O valor de " + x + " somado com "+ y +" é: " + (x + y));

        //sem o Scanner
        x = -30;
        y = 10;
        int soma = x + y;

        System.out.println("SOMA = " + soma);

        x = 0;
        y = 0;
        soma = x + y;

        System.out.println("SOMA = " + soma);



        sc.close();
    }
}
