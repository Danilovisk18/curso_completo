package Vulpes.Curso.Modulo10._01_vetores;

import java.util.Locale;
import java.util.Scanner;

public class Vetor01 {
    public static void main(String[] args){
        /*Criar um programa para ler um número inteiro N e a altura de N pessoas. Guardar
        as N alturas em um vetor. Em seguida mostrar qual é a altura média das pessoas*/
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        //Criando um vetor - pedindo o tamanho do vetor
        System.out.print("Qual é o tamanho do vetor que gostaria de criar?: ");
        int N = sc.nextInt();

        //Usando o valor N para criar o vetor
        double[] altura = new double[N];
        int cont = 1;
        double media = 0.0;

        for(int i = 0; i < altura.length; i++){
            System.out.print("Informe a altura da " + cont + "ª pessoa: ");
            altura[i] = sc.nextDouble();
            cont++;
        }

        for(int i = 0; i < altura.length; i++){
            media += altura[i];
        }

        media = media/altura.length;
        System.out.printf("Altura média: %.2f",media);

        sc.close();
    }
}
