package Vulpes.Curso.Modulo10.Exercicio12.Main;

import java.util.Locale;
import java.util.Scanner;

import Vulpes.Curso.Modulo10.Exercicio12.Entities.Aluno;

public class problema_pensionato {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Aluno al = new Aluno();
        Aluno[] a = new Aluno[11];

        al.preencherVetAluno(sc, a);

        System.out.println("\nQuartos ocupados: ");
        for(int i = 0; i< a.length;i++){
            if(a[i] != null){
                System.out.print("\nQuarto " + a[i].getQuarto() + ":");
                System.out.print(", Nome: " + a[i].getNome());
                System.out.println(", Email: " + a[i].getEmail());
            }
        }
        System.out.println("\nQuartos desocupados: ");
        for(int i = 0; i< a.length;i++){
            if(a[i] == null){
                System.out.println("\nQuarto " + i + ": VAZIO");
            }
        }
    }
}
