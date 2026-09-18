package Vulpes.Curso.Modulo10.Exercicio12.Entities;

import java.util.Scanner;

public class Aluno {
    private String nome;
    private String email;
    private int quarto;

    public Aluno(){}

    public Aluno(String nome, String email, int quarto){
        this.nome = nome;
        this.email = email;
        this.quarto = quarto;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public int getQuarto(){
        return quarto;
    }

    public void setQuarto(int quarto){
        this.quarto = quarto;
    }

    public void preencherVetAluno(Scanner sc, Aluno[] a){
        System.out.print("Quantos alunos irão ocupar os quarto?(de 1 a 10): ");
        int n = sc.nextInt();
        boolean vf = true;
        while (vf){
            if(n >= 1 || n <=10){
                vf = false;
            }else{
                System.out.println("Erro, o número escolhido é maior que o número de quartos.");
                System.out.print("Tente de novo: ");
                n = sc.nextInt();
            }
        }

        for(int i = 0; i < n;i++){
            System.out.println("\nAluguel " + (i+1) + "#");
            System.out.print("Nome: ");
            sc.nextLine();
            String nome = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Quarto: ");
            int quarto = sc.nextInt();
            vf = true;
            while(vf){
                if(quarto >= 0 && quarto <= 10 && a[quarto] == null){
                    a[quarto] = new Aluno(nome, email, quarto);
                    vf = false;
                }else{
                    System.out.println("Erro, o quarto escolhido não se encaixa na quantidade ou está ocupado.");
                    System.out.print("Tente de novo: (1 a 10) > ");
                    quarto = sc.nextInt();
                }
            }
        }
    }
}
