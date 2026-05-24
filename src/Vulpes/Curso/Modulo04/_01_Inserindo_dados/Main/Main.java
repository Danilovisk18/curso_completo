package Vulpes.Curso.Modulo04._01_Inserindo_dados.Main;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        //Usando o nextLine que lê a quebra de linha, o que permite escrever nomes completos

        //Exemplo de quando o uso do nextLine sai errado
        System.out.print("Informe a sua idade: ");
        int idadeE = sc.nextInt();

        System.out.print("Informe o seu nome: ");
        String nomeE = sc.nextLine();

        //Quando o nextLine é usado antes de qualquer outro tipo de next, ele absorve a quebra de linha
        System.out.printf("Seu nome é %s e você tem %d anos%n%n",nomeE, idadeE);


        //Exemplo quando o uso do nextLine sai certo
        System.out.print("Informe o seu nome: ");
        String nome = sc.nextLine();

        
        System.out.print("Informe a sua idade: ");
        int idade = sc.nextInt();

        System.out.printf("Seu nome é %s e você tem %d anos%n%n",nome, idade);

        //Exemplo de como corrigir o erro do uso de nextLine
        System.out.print("Informe a sua idade: ");
        int idadeC = sc.nextInt();

        System.out.print("Informe o seu nome: ");
        //Usamos um nextLine extra para absorbver a quebra de linha
        sc.nextLine();
        String nomeC = sc.nextLine();

        System.out.printf("Seu nome é %s e você tem %d",nomeC, idadeC);



        sc.close();
    }
}
