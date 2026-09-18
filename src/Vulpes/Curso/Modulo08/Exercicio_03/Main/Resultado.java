package Vulpes.Curso.Modulo08.Exercicio_03.Main;

import java.util.Locale;
import java.util.Scanner;

import Vulpes.Curso.Modulo08.Exercicio_03.Entities.Boletim;

public class Resultado {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Boletim bol = new Boletim();
        int n = 1;
        System.out.print("Informe o nome do aluno: ");
        bol.nome = sc.nextLine();
        bol.checkNota1(sc, n);
        n ++;
        bol.checkNota2(sc, n);
        n++;
        bol.checkNota2(sc, n);

        bol.resultado();

        sc.close();
    }
}
