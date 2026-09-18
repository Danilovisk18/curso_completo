package Vulpes.Curso.Modulo08.Exercicio_02.Main;

import java.util.Locale;
import java.util.Scanner;

import Vulpes.Curso.Modulo08.Exercicio_02.Entities.Funcionario;

public class func {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Funcionario func = new Funcionario();

        System.out.print("Informe o nome do funcionário: ");
        func.nome = sc.nextLine();
        System.out.print("Informe o salário bruto: R$ ");
        func.salariobruto = sc.nextDouble();
        System.out.print("Informe a taxa: ");
        func.imposto = sc.nextDouble();

        System.out.print(func);

        func.aumentosalarial(sc);

        sc.close();
    }
}
