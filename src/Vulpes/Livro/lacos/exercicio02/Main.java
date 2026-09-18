package Vulpes.Livro.lacos.exercicio02;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe um valor para a tabuada: ");
        int x = sc.nextInt();
        for(int i = 0; i <=20 ;i++){
            System.out.println(i + " x " + x + " = " + (i*x));
        }

        sc.close();
    }
}
