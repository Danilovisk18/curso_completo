package Vulpes.Curso.Modulo10.Exercicio07;

import java.util.Locale;
import java.util.Scanner;

import util.Vetor.Flutuante;

public class abaixo_da_media {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Flutuante flu = new Flutuante();

        double[] vetor = flu.criarVetor(sc);
        flu.preencher(vetor, sc);

        double media = 0.0;

        for(int i = 0; i < vetor.length; i++){
            media += vetor[i];
        }
        media /= vetor.length;

        System.out.printf("%nMÉDIA DO VETOR: %.3f",media);
        System.out.println("\nelementos abaixo da média:".toUpperCase());

        for(int i = 0;i < vetor.length; i++){
            if(vetor[i] < media){
                System.out.println(vetor[i]);
            }
        }

        sc.close();
    }
}
