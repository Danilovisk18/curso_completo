package Vulpes.Curso.Modulo10.Exercicio01;

import java.util.Scanner;
import util.Vetor.Inteiro;

public class Negativos{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Inteiro it = new Inteiro();
        boolean verdade = true;

        int ite[] = it.criarVetor(sc,verdade);
        int cont = 1;

        for(int i = 0; i< ite.length;i++){
            System.out.print("Informe o " + cont + "º valor: ");
            ite[i] = sc.nextInt();
            cont++;
        }

        System.out.println("-\nnúmeros negativos-".toUpperCase());
        for(int i = 0;i < ite.length;i++){
            if(ite[i] < 0){
                System.out.println(ite[i]);
            }
        }

        sc.close();
    }
}