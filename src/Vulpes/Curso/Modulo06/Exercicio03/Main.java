package Vulpes.Curso.Modulo06.Exercicio03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("-programa para ler quantidade de preferências-".toUpperCase());
        System.out.print("Informe a sua preferência:\n1 - Álcool\n2 - Gasolina\n3 - Diesel\n4 - Fim\n> ");

        int pref = 5;
        int gas = 0;
        int alc = 0;
        int diesel = 0;

        while(pref != 4){
            pref = sc.nextInt();

            if(pref == 1){
                alc += 1;
                System.out.print("> ");
            }else if(pref == 2){
                gas += 1;
                System.out.print("> ");
            }else if(pref == 3){
                diesel += 1;
                System.out.print("> ");
            }else if(pref == 4){
                System.out.println("muito obrigado".toUpperCase());
                System.out.printf("Álcool: %d%n",alc);
                System.out.printf("Gasolina: %d%n",gas);
                System.out.printf("Diesel: %d%n",diesel);
            }else{
                System.out.println("Inválido tente um valor entre 1 e 4.");
                System.out.print("> ");
            }
        }

        sc.close();
    }
}
