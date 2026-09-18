package Vulpes.Curso.Modulo10.Exercicio10.Main;

import java.util.Locale;
import java.util.Scanner;

import Vulpes.Curso.Modulo10.Exercicio10.Entities.Aluno;

public class aprovados {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Aluno a = new Aluno();

        Aluno[] al = a.vetorAluno(sc);
        a.preenchendo(sc,al);

        System.out.println("\nAlunos aprovados:");
        for(int i = 0; i < al.length;i++){
            double media = (al[i].getNota1() + al[i].getNota2())/2;
            if(media >= 6){
                System.out.printf("%s com uma média de: %.1f%n",al[i].getNome(),media);
            }
        }

        sc.close();
    }
}
