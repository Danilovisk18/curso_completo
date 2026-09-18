package Vulpes.Curso.Modulo05.Exercicio04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("-programa para ler tempo de jogo-".toUpperCase());
        System.out.print("Informe que horas começou o jogo (formato 24h): ");
        int ini = sc.nextInt();
        System.out.print("Informe que horas o jogo acabou: ");
        int fin = sc.nextInt();

        int dia = 24;
        int temp = 0;

        if(ini + fin >= 24){
            dia -= ini;
            dia += fin;
            temp += dia;
            System.out.printf("O jogo durou %d horas.",temp);
        }else if (ini + fin == 0){
            dia -= ini;
            dia += fin;
            temp += dia;
            System.out.printf("O jogo durou %d horas.",temp);
        }else{
            temp = ini + fin;
            System.out.printf("O jogo durou %d horas.",temp);
        }

        sc.close();
    }
}
