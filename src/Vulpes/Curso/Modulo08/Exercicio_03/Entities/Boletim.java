package Vulpes.Curso.Modulo08.Exercicio_03.Entities;

import java.util.Scanner;

public class Boletim {
    public String nome;
    public double nota1;
    public double nota2;
    public double nota3;

    public void checkNota1(Scanner sc, int nDiv){
        System.out.print("Insira a " + nDiv + "ª nota: ");
        nota1 = sc.nextDouble();
        while(nota1 > 30 || nota1 < 0){
            nota1 = sc.nextDouble();
        }
        ;
    }

    public void checkNota2(Scanner sc, int nDiv){
        System.out.print("Insira a " + nDiv + "ª nota: ");
        double nota = sc.nextDouble();
        while(nota > 35 || nota < 0){
            nota = sc.nextDouble();
        }
        if(nDiv == 2){
            nota2 = nota;
        }else if(nDiv ==3){
            nota3 = nota;
        };
    }

    public void resultado(){
        if(nota1 + nota2 + nota3 >= 60){
            System.out.print("\nAluno: "+ nome + "\nNota final: " + String.format("%.2f",total()) +"\nPASSOU");
        }
        else{
            System.out.print("\nAluno: "+ nome +"\nNota final: " + String.format("%.2f",total()) + "\nREPROVADO\nFaltando: " + (60 - total()));
        }
    }

    public double total(){
        double tot = nota1 + nota2 + nota3;
        return tot;
    }
}
