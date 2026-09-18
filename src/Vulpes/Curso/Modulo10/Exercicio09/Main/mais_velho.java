package Vulpes.Curso.Modulo10.Exercicio09.Main;

import java.util.Locale;
import java.util.Scanner;

import Vulpes.Curso.Modulo10.Exercicio09.Entities.Pessoa;

public class mais_velho {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe quantas pessoas você vai digitar: ");
        int n = sc.nextInt();

        Pessoa[] p = new Pessoa[n];

        for(int i=0;i<p.length;i++){
            System.out.println("\n-pessoa ".toUpperCase() + (i+1) + "-");
            sc.nextLine();
            System.out.print("Informe o nome : ");
            String nome = sc.nextLine();
            System.out.print("Informe a idade: ");
            int idade = sc.nextInt();
            p[i] = new Pessoa(nome, idade);
        }
        int maior = p[0].getIdade();
        int posi = 0;

        for(int i = 0;i < p.length;i++){
            if(p[i].getIdade() > maior){
                maior = p[i].getIdade();
                posi = i;
            }
        }

        System.out.println("\nPessoa mais velha");
        System.out.println("Nome: " + p[posi].getNome());
        System.out.println("Idade: " + p[posi].getIdade());
        sc.close();
    }
}
