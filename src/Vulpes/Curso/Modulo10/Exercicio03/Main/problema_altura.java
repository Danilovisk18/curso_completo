package Vulpes.Curso.Modulo10.Exercicio03.Main;

import java.util.Locale;
import java.util.Scanner;

import Vulpes.Curso.Modulo10.Exercicio03.Entities.Pessoa;

public class problema_altura {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int cont = 1;
        double media = 0.0;
        double porcent = 0.0;

        System.out.print("Quantas pessoas serão digitadas?: ");
        int n = sc.nextInt();

        Pessoa [] p = new Pessoa[n];

        for(int i = 0; i < p.length;i++){
            System.out.println("\n-Dados da " + cont + "ª pessoa-");
            System.out.print("Nome: ");
            sc.nextLine();
            String nome = sc.nextLine();
            System.out.print("Idade: ");
            int idade = sc.nextInt();
            System.out.print("Altura: ");
            double altura = sc.nextDouble();

            p[i] = new Pessoa(nome, idade, altura);
            cont++;
        }

        //Somando as alturas e calculando média
        for(int i = 0; i < p.length;i++){
            media += p[i].getAltura();
            if(p[i].getIdade() < 16){
                porcent++;
            }
        }

        media /= p.length;

        //Calculando porcentagem de pessoas com mais de 16 anos;
        porcent = porcent/p.length * 100.0;

        System.out.printf("%nAltura média: %.2f%n",media);
        System.out.printf("Pessoas com menos de 16 anos: %.1f%%%n",porcent);

        for(int i = 0;i < p.length;i++){
            if(p[i].getIdade() < 16){
                System.out.println(p[i].getNome());
            }
        }
        sc.close();
    }
}
