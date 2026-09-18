package Vulpes.Curso.Modulo06.Exercicio04.Main;
import Vulpes.Curso.Modulo06.Exercicio04.Entities.ColetandoValor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("-programa para achar valores ímpares em um intervalo-".toUpperCase());
        int n = ColetandoValor.valor(sc);
        
        System.out.println("");

        for(int i = 1; i < n; i ++){
            if(i%2 != 0){
                System.out.println(i);
            }
        }

        sc.close();
    }
}
