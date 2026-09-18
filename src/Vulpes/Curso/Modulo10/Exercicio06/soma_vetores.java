package Vulpes.Curso.Modulo10.Exercicio06;

import java.util.Locale;
import java.util.Scanner;

import util.Vetor.Inteiro;

public class soma_vetores {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Inteiro it = new Inteiro();

        System.out.print("Informe o tamanho dos vetores: ");
        int n = sc.nextInt();

        int[] vetorA = it.criarVetor(n);
        int[] vetorB = it.criarVetor(n);
        int[] vetorC = it.criarVetor(n);

        System.out.println("\n-vetor a-".toUpperCase());
        it.preencher(vetorA, sc);
        System.out.println("\n-vetor B-".toUpperCase());
        it.preencher(vetorB, sc);

        System.out.println("\n-vetor resultante".toUpperCase());
        for(int i = 0;i < vetorC.length;i++){
            vetorC[i] = vetorA[i] + vetorB[i];
            System.out.println(vetorC[i]);
        }

        sc.close();
    }
}
