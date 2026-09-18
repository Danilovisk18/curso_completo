package Vulpes.Curso.Modulo10.Exercicio10.Entities;

import java.util.Scanner;

public class Aluno {
    private String nome;
    private double nota1;
    private double nota2;

    public Aluno(){
    }

    public Aluno(String nome, double nota1, double nota2){
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    //Criando vetor do tipo aluno
    public Aluno[] vetorAluno(Scanner sc){
        System.out.print("Informe a quantidade de alunos: ");
        int n = sc.nextInt();

        Aluno[] a = new Aluno[n];
        return a;
    }

    //Preenchendo vetor do tipo aluno
    public void preenchendo(Scanner sc, Aluno[] a){
        for(int i = 0; i < a.length; i++){
            System.out.println("\nAluno " + (i+1));
            System.out.print("Informe o nome do aluno: ");
            sc.nextLine();
            String nome = sc.nextLine();
            System.out.print("Informe a primeira nota do aluno: ");
            double nota1 = sc.nextDouble();
            System.out.print("Informe a segunda nota do aluno: ");
            double nota2 = sc.nextDouble();

            a[i] = new Aluno(nome, nota1, nota2);
        }
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public double getNota1(){
        return nota1;
    }

    public void setNota1(double nota1){
        this.nota1 = nota1;
    }

    public double getNota2(){
        return nota2;
    }

    public void setNota2(double nota2){
        this.nota2 = nota2;
    }
}
