package Vulpes.Curso.Modulo10._02_maisvetores.Main;

import java.util.Locale;
import java.util.Scanner;

import Vulpes.Curso.Modulo10._02_maisvetores.Entities.Produto;

public class Principal {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe a quantidade de produtos que gostaria de registrar: ");
        int n = sc.nextInt();
        sc.nextLine();

        Produto [] p = new Produto[n];
        int c = 1;

        //Preenchendo cada posição da classe produto com nome e preço
        for(int i = 0; i < p.length;i++){
            System.out.println("-produto ".toUpperCase() + c + "-");
            System.out.print("Informe o nome do produto: ");
            String nome = sc.nextLine();
            System.out.print("Informe o preço do produto: ");
            double preco = sc.nextDouble();
            sc.nextLine();

            p[i] = new Produto(nome, preco);
            c++;
        }
        c = 1;
        double media = 0.0;

        //Somando todos os valores dos PREÇOS usando o getPrice
        for(int i = 0;i < p.length; i++ ){
            media += p[i].getPreco();
        }

        media = media/p.length;

        //Imprimindo os elementos do vetor
        for(int i = 0; i < p.length;i++){
            System.out.println("\n-produto ".toUpperCase() + c + "-");
            System.out.println(p[i]);
            c++;
        }

        //Imprimindo o valor da média com limite de duas casas decimais
        System.out.printf("\nPreço médio: %.2f",media);

        sc.close();
    }
}
