package util.Vetor;

import java.util.Scanner;

public class Texto {
    public String [] criarVetor(Scanner sc){
        System.out.print("Informe o tamanho do vetor: ");
        int n = sc.nextInt();

        String [] vect = new String[n];
        return vect;
    }

    public void preencher(String [] vect, Scanner sc){
        int contador = 1;
        for(int i = 0;i < vect.length;i++){
            System.out.print("Digite o " + contador + "º valor: ");
            vect[i] = sc.nextLine();
            contador++;
        }
    }

    public void Imprimir(String [] vect){
        for(int i = 0; i < vect.length;i++){
            System.out.print("Posição " + i + ": " + vect[i]);
        }
    }

    public void Imprimir(String [] vect, String texto){
        for(int i = 0; i < vect.length;i++){
            System.out.print(texto + vect[i]);
        }
    }

    public void Imprimir(String [] vect, String texto, int contador){
        for(int i = 0; i < vect.length;i++){
            System.out.print(contador + texto + vect[i]);
        }
    }
}
