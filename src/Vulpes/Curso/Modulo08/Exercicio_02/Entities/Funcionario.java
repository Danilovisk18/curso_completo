package Vulpes.Curso.Modulo08.Exercicio_02.Entities;

import java.util.Scanner;

public class Funcionario {
    public String nome;
    public double salariobruto;
    public double imposto;

    public double salarioliquido(){
        double sal = 0.0;
        sal = salariobruto - imposto;
        return sal;
    }

    public String toString(){
        return "\nFuncionário: " + nome
        + ", R$ " + String.format("%.2f",salarioliquido());
    }

    public void aumentosalarial(Scanner sc){
        System.out.print("\n\nInforme o aumento em porcentagem: ");
        double perc = sc.nextDouble();
        salariobruto += (salariobruto * perc/100);

        System.out.print("Dados atualizados:\nFuncionário: " + nome + ", R$ " + String.format("%.2f",salarioliquido()));
    }
}
