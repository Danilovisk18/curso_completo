package Vulpes.Curso.Modulo10.Exercicio11.Main;

import java.util.Locale;
import java.util.Scanner;

import Vulpes.Curso.Modulo10.Exercicio11.Entities.Pessoa;

public class dados_pessoas {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Pessoa pes = new Pessoa();

        Pessoa[] p = pes.criandoPessoa(sc);
        pes.preenchendo(p, sc);

        double menor = p[0].getAltura();
        double maior = p[0].getAltura();
        double mediaM = 0.0;
        double mediaH = 0.0;
        int contadorM = 0;
        int contadorF = 0;

        //Laço para encontrar a maior e a menor altura
        for(int i = 0; i < p.length;i++){
            if(p[i].getAltura() > maior){
                maior = p[i].getAltura();
            }
            if(p[i].getAltura() < menor){
                menor = p[i].getAltura();
            }
        }

        //Calculando média das alturas
        for(int i = 0; i < p.length;i++){
            if(p[i].getSexo() == 'F'){
                mediaM += p[i].getAltura();
                contadorF++;
            }
            if(p[i].getSexo() == 'M'){
                mediaH += p[i].getAltura();
                contadorM++;
            }
        }
        mediaH /= contadorM;
        mediaM /= contadorF;

        System.out.println("\nMaior altura: " + maior);
        System.out.println("Menos altura: " + menor);

        System.out.printf("%nMédia da altura das mulheres: %.2f%n",mediaM);
        System.out.printf("Média da altura dos homens: %.3f%n",mediaH);

        System.out.println("\nNúmero de mulheres: " + contadorF);
        System.out.println("Número de homens: " + contadorM);
    }
}
