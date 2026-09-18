package Vulpes.Curso.Modulo10.Exercicio05;

import java.util.Locale;
import java.util.Scanner;

import util.Vetor.Flutuante;

public class maior_posicao {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Flutuante it = new Flutuante();

        double[] vetor = it.criarVetor(sc);
        it.preencher(vetor, sc);

        double maior = vetor[0];
        int posi = 0;

        for(int i = 0; i < vetor.length;i++){
            if(vetor[i] > maior){
                maior = vetor[i];
                posi = i;
            }
        }

        System.out.printf("%nMaior valor: %.1f%n",maior);
        System.out.println("Posição: " + posi);

        sc.close();
    }
}
