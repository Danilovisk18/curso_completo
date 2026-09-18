package Vulpes.Curso.Modulo06.Exercicio02.Main;
import Vulpes.Curso.Modulo06.Exercicio02.Entities.Quadrante;

import java.util.Scanner;

public class Main2 {
        Scanner sc = new Scanner(System.in);
        System.out.println("-programa para achar quadrante com classe auxiliar-".toUpperCase());
        int x = 1;
        int y = 1;

        while(x !=  0 && y != 0){
            System.out.print("Insira o valor de x: ");
            x = sc.nextInt();
            System.out.print("Insira o valor de y: ");
            y = sc.nextInt();

            Quadrante.VerificarQuadrante(x, y);
        }

        sc.close();
}
