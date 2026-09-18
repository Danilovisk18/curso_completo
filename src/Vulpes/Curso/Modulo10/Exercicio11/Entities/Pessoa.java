package Vulpes.Curso.Modulo10.Exercicio11.Entities;

import java.util.Scanner;

public class Pessoa {
    private char sexo;
    private double altura;

    public Pessoa(){
    }

    public Pessoa(char sexo, double altura){
        this.sexo = sexo;
        this.altura = altura;
    }

    //Criando vetor do tipo pessoa
    public Pessoa[] criandoPessoa(Scanner sc){
        System.out.print("Quantas pessoas você vai registrar?: ");
        int n = sc.nextInt();
        Pessoa[] p = new Pessoa[n];

        return p;
    }

    //Preenchendo o vetor do tipo pessoa
    public void preenchendo(Pessoa[] p, Scanner sc){

        for(int i = 0; i < p.length;i++){
            System.out.println("\nPessoa " + (i+1));
            System.out.print("Informe a altura: ");
            double altura = sc.nextDouble();
            System.out.print("Informe o gênero: (M/F) ");
            char sexo = sc.next().charAt(0);
            sexo = Character.toUpperCase(sexo);

            p[i] = new Pessoa(sexo, altura);
        }
    }

    public char getSexo(){
        return sexo;
    }

    public void setSexo(char sexo){
        this.sexo = sexo;
    }

    public double getAltura(){
        return altura;
    }

    public void setAltura(double altura){
        this.altura = altura;
    }


}
