package Vulpes.Curso.Modulo10.Exercicio02;

import java.util.Locale;
import java.util.Scanner;

import util.Vetor.Flutuante;

public class soma_vetor {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Flutuante flu = new Flutuante();
        double media = 0.0;

        double[] vetor = flu.criarVetor(sc);
        flu.preencher(vetor, sc);

        String teixto = "\nvalores = ".toUpperCase();
        flu.Imprimir(vetor,teixto);

        for(int i = 0; i < vetor.length;i++){
            media += vetor[i];
        }
        System.out.printf("%nSOMA = %.2f",media);
        media /= vetor.length;

        System.out.printf("%nMÉDIA = %.2f", media);

        sc.close();
    }
}
