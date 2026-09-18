package Vulpes.Curso.Modulo05.Exercicio08;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.println("-programa para calcular imposto-".toUpperCase());
        System.out.print("Informe a sua renda: ");
        double renda = sc.nextDouble();

        if(renda >= 0.00 && renda <= 2000.00){
            System.out.println("Isento de imposto.");
        }else if(renda >= 2000.01 && renda <= 3000.00){
            double impostoMaior = renda - 2000.00;
            double impostoMenor = renda - impostoMaior;
            impostoMaior = (8*impostoMaior)/100;
            impostoMenor = 0;

            double imposto = impostoMaior + impostoMenor;

            System.out.printf("O imposto é de: R$ %.2f",imposto);
            

        }else if(renda >= 3000.01 && renda <= 4500.00){
            double impostoMaior = renda - 3000.00;
            double impostoMenor = (renda - impostoMaior) - 2000;
            impostoMaior = (18*impostoMaior)/100;
            impostoMenor = (8*impostoMenor)/100;

            double imposto = impostoMaior + impostoMenor;

            System.out.printf("O imposto é de: R$ %.2f",imposto);
        }else if(renda > 4500.0){
            double impostoMaior = renda - 4500.00;
            double impostoMenor = (renda - impostoMaior) - 2000;
            impostoMaior = (28*impostoMaior)/100;
            impostoMenor = (18*impostoMenor)/100;

            double imposto = impostoMaior + impostoMenor - 100;

            System.out.printf("O imposto é de: R$ %.2f",imposto);
        }else{
            System.out.println("Erro.");
        }

        sc.close();
    }
}
