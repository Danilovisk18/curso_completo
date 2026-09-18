package Vulpes.Curso.Modulo06.Exercicio05;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("-programa para achar quantos valores estão dentro e fora-".toUpperCase());
        System.out.print("Insira o tamanho do laço: ");
        int n = sc.nextInt();
        int dentro = 0, fora = 0;

        for(int i = 0; i < n; i++){
            System.out.print("Insira um valor qualquer ou no intervalo (10,20): ");
            int valor = sc.nextInt();
            if(valor >= 10 && valor <= 20){
                dentro += 1;
            }else{
                fora += 1;
            }
        }

        System.out.printf("in %d%nout %d",dentro,fora);

        sc.close();
    }
}
