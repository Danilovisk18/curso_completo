package Vulpes.Curso.Modulo05.Exercicio06;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("-programa para verificar intervalo-".toUpperCase());
        System.out.print("Informe um valor qualquer: ");
        double valor = sc.nextDouble();
        
        if(valor >= 0 && valor <= 25){
            System.out.printf("O valor %.2f está no intervalo [0,25].",valor);
        }else if(valor >= 25 && valor <= 50){
            System.out.printf("O valor %.2f está no intervalo [25,50].",valor);
        }else if(valor >= 50 && valor <= 75){
            System.out.printf("O valor %.2f está no intervalo [50,75].",valor);
        }else if(valor >= 75 && valor <= 100){
            System.out.printf("O valor %.2f está no intervalo [75,100].",valor);
        }else{
            System.out.printf("O valor %.2f está fora do intervalo.",valor);
        }

        sc.close();
    }
}
