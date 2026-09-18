package Vulpes.Curso.Modulo06.Exercicio09;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("-programa para calcular divisores-".toUpperCase());
        System.out.print("Insira um valor n qualquer: ");
        int n = sc.nextInt();

        for(int i = 1;i <= n;i++){
            if(n%i == 0){
                System.out.println(i);
            }
        }

        sc.close();
    }
}
