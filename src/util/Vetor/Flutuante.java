package util.Vetor;

import java.util.Scanner;

public class Flutuante {
    public double [] criarVetor(Scanner sc){
        System.out.print("Informe o tamanho do vetor: ");
        int n = sc.nextInt();

        double [] vect = new double[n];
        return vect;
    }

    public void preencher(double [] vect, Scanner sc){
        int contador = 1;
        for(int i = 0;i < vect.length;i++){
            System.out.print("Digite o " + contador + "º valor: ");
            vect[i] = sc.nextDouble();
            contador++;
        }
    }


    public void Imprimir(double [] vect){
        for(int i = 0; i < vect.length;i++){
            System.out.print("Posição " + i + ": " + vect[i]);
        }
    }

    public void Imprimir(double [] vect, String titulo){
        for(int i = 0; i < vect.length;i++){
            if(i == 0){
                System.out.print(titulo + vect[i] + " ".repeat(3));
            }else{
                System.out.print(vect[i]+ " ".repeat(3));
            }
        }
    }

    public void Imprimir(double [] vect, String texto, int contador){
        for(int i = 0; i < vect.length;i++){
            System.out.print(contador + texto + vect[i]);
        }
    }
}
