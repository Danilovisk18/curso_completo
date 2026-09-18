package Vulpes.Curso.Modulo06.Exercicio01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int senha = 2002;
        int entrada = 0;

        while(entrada != senha){
            System.out.print("Insira a senha: ");
            entrada = sc.nextInt();
            if(senha == entrada){
                System.out.println("Acesso permitido.");
            }else{
                System.out.println("Acesso negado.");
            }
        }

        sc.close();
    }
}
