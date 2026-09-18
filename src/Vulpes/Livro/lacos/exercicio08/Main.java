package Vulpes.Livro.lacos.exercicio08;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = 1,y = 0,z = 1;

        System.out.print("Informe quantos incrementos deseja: ");
        int n = sc.nextInt();

        System.out.println("1");

        for(int i = 0; i <= n; i++){
            x += y;
            y = z;
            System.out.println(x);
            z = x;
        }

        sc.close();
    }
}
