package Vulpes.Curso.Modulo08.Exercicio_01.Main;

import java.util.Scanner;

import Vulpes.Curso.Modulo08.Exercicio_01.Entities.Rectangle;

import java.util.Locale;

public class rec {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Rectangle rec = new Rectangle();
        System.out.print("Informe o valor da base em cm: ");
        rec.largura = sc.nextDouble();
        System.out.print("Informe o valor da altura em cm: ");
        rec.altura = sc.nextDouble();

        System.out.print(rec);

        sc.close();
    }
}
