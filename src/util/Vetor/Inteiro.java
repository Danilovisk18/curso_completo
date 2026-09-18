package util.Vetor;

import java.util.Scanner;

public class Inteiro {
    public int [] criarVetor(Scanner sc){
        System.out.print("Informe o tamanho do vetor: ");
        int n = sc.nextInt();

        int [] vect = new int[n];
        return vect;
    }
    public int [] criarVetor(int n){
        int [] vect = new int[n];
        return vect;
    }

    //Limite de Tamanho
    public int [] criarVetor(Scanner sc, boolean vf){
        System.out.print("Informe o tamanho do vetor: ");
        int n = sc.nextInt();

        while(vf){
        if(n > 10){
            System.out.println("O limite é 10, tente novamente.");
            System.out.print("> ");
            n = sc.nextInt();
        }
        else if(n <= 0){
            System.out.println("O vetor não pode ser menor ou igual a 0, tente novamente.");
            System.out.print("> ");
            n = sc.nextInt();
        }else{
            vf = false;
        }
        }
        int [] vect = new int[n];

        return vect;
    }
    
    //Preencher vetor
    public void preencher(int [] vect, Scanner sc){
        int contador = 1;
        for(int i = 0;i < vect.length;i++){
            System.out.print("Digite o " + contador + "º valor: ");
            vect[i] = sc.nextInt();
            contador++;
        }
    }

    public void Imprimir(int [] vect){
        System.out.println();
        for(int i = 0; i < vect.length;i++){
            System.out.println("Posição " + i + ": " + vect[i]);
        }
    }

    public void Imprimir(int [] vect, String texto){
        for(int i = 0; i < vect.length;i++){
            System.out.println(texto + vect[i]);
        }
    }

    public void Imprimir(int [] vect, String texto, int contador){
        for(int i = 0; i < vect.length;i++){
            System.out.println(contador + texto + vect[i]);
        }
    }
}
