package util.Vetor;

import java.util.Scanner;

public class Logico {
    public boolean [] criarVetor(Scanner sc){
        System.out.print("Informe o tamanho do vetor: ");
        int n = sc.nextInt();

        boolean [] vect = new boolean[n];
        return vect;
    }

    public void preencher(boolean [] vect, Scanner sc){
        int contador = 1;
        for(int i = 0;i < vect.length;i++){
            System.out.print("Digite o " + contador + "º valor: ");
            vect[i] = sc.nextBoolean();
            contador++;
        }
    }

    public void Imprimir(boolean [] vect){
        for(int i = 0; i < vect.length;i++){
            System.out.print("Posição " + i + ": " + vect[i]);
        }
    }

    public void Imprimir(boolean [] vect, String texto){
        for(int i = 0; i < vect.length;i++){
            System.out.print(texto + vect[i]);
        }
    }

    public void Imprimir(boolean [] vect, String texto, int contador){
        for(int i = 0; i < vect.length;i++){
            System.out.print(contador + texto + vect[i]);
        }
    }
}
