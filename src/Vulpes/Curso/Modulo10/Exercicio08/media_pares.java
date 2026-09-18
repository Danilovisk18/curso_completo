package Vulpes.Curso.Modulo10.Exercicio08;

import java.util.Locale;
import java.util.Scanner;

import util.Vetor.Inteiro;

public class media_pares {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Inteiro it = new Inteiro();

        int[] vetor = it.criarVetor(sc);
        it.preencher(vetor, sc);

        double media = 0.0;
        int contador = 0;
        for(int i = 0; i < vetor.length;i++){
            if((double) vetor[i] %2 == 0){
                media += vetor[i];
                contador++;
            }
        }

        if(contador > 0){
            media /= contador;
            System.out.printf("\nMÉDIA DOS PARES: %.1f",media);
        }else{
            System.out.println("\nNENHUM NÚMERO PAR.");
        }


        sc.close();
    }
}
