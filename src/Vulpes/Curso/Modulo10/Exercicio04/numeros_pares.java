package Vulpes.Curso.Modulo10.Exercicio04;

import java.util.Locale;
import java.util.Scanner;

import util.Vetor.Inteiro;

public class numeros_pares {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Inteiro it = new Inteiro();

        int[] vetor = it.criarVetor(sc);
        int cont = 0;
        it.preencher(vetor, sc);

        System.out.println("-números pares-".toUpperCase());
        for(int i = 0;i < vetor.length; i++){
            if(vetor[i] %2 == 0){
                System.out.print(vetor[i] + " ".repeat(3));
                cont++;
            }
        }

        System.out.print("\nquantidade de pares = ".toUpperCase() + cont);

        sc.close();
    }
}
