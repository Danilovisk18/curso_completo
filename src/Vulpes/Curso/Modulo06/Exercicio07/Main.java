package Vulpes.Curso.Modulo06.Exercicio07;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.println("-programa para dividir n pares de números-".toUpperCase());
        System.out.print("Insira o tamanho do laço: ");

        int n = sc.nextInt();
        double a,b,resu;

        for(int i = 0;i < n;i++){
            System.out.println("Laço " + (i+1) + ":");
            System.out.print("Insira o valor do numerador: ");
            a = sc.nextDouble();
            System.out.print("Insira o valor do denominador: ");
            b = sc.nextDouble();

            if(b ==0){
                System.out.println("Impossível dividir por 0.\n");
            }else{
                resu = a/b;
                System.out.println(resu + "\n");
            }
        }

        sc.close();
    }
}
