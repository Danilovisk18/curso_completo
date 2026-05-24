package Vulpes.Curso.Modulo04.Exercicio06;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Exercício de peças
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        //Produto 1
        System.out.print("Informe o código, a quantidade e o valor da peça 1: ");
        int codigo = sc.nextInt();
        int quant = sc.nextInt();
        double valor = sc.nextDouble();

        System.out.print("\nInforme o código, a quantidade e o valor da peça 2: ");
        int codigo2 = sc.nextInt();
        int quant2 = sc.nextInt();
        double valor2 = sc.nextDouble();
        
        double valorTotal = (quant * valor + quant2 * valor2);
        System.out.printf("VALOR A PAGAR: R$ %.2f",valorTotal);

        //Produto 2
        System.out.print("\nInforme o código, a quantidade e o valor da peça 1: ");
        codigo = sc.nextInt();
        quant = sc.nextInt();
        valor = sc.nextDouble();

        System.out.print("\nInforme o código, a quantidade e o valor da peça 2: ");
        codigo2 = sc.nextInt();
        quant2 = sc.nextInt();
        valor2 = sc.nextDouble();
        
        valorTotal = (quant * valor + quant2 * valor2);
        System.out.printf("VALOR A PAGAR: R$ %.2f",valorTotal);

        //Produto 3
        System.out.print("\nInforme o código, a quantidade e o valor da peça 1: ");
        codigo = sc.nextInt();
        quant = sc.nextInt();
        valor = sc.nextDouble();

        System.out.print("\nInforme o código, a quantidade e o valor da peça 2: ");
        codigo2 = sc.nextInt();
        quant2 = sc.nextInt();
        valor2 = sc.nextDouble();
        
        valorTotal = (quant * valor + quant2 * valor2);
        System.out.printf("VALOR A PAGAR: R$ %.2f",valorTotal);
        

        sc.close();
    }
}
