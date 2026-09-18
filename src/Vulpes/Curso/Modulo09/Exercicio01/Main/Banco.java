package Vulpes.Curso.Modulo09.Exercicio01.Main;

import java.util.Locale;
import java.util.Scanner;

import Vulpes.Curso.Modulo09.Exercicio01.Entities.Usuario;

public class Banco {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        /*DICA DE MELHORIA - Poderia instanciar a variável da seguinte maneira para não precisar de um método
        
        
        Operacao */

        System.out.println("-programa banco-".toUpperCase());
        System.out.print("Informe o número da conta: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Informe o nome do usuário: ");
        String nome = sc.nextLine();
        System.out.print("Há um saldo inicial?: (sim/não) \n> ");
        char resp = sc.next().charAt(0);
        boolean vf = true;

        do{
            if(resp != 's' && resp != 'S' && resp != 'N' && resp != 'n'){
                System.out.println("Operação inválida, tente novamente.");
                System.out.print("> ");
                resp = sc.next().charAt(0);
            }else{
                vf = false;
            }
        }while(vf);

        if(resp == 's' || resp == 'S'){
            System.out.print("Informe o valor do saldo inicial: ");
            double saldo = sc.nextDouble();
            Usuario user = new Usuario(nome, id, saldo);
            System.out.println(user);
            operacao(user, sc);
        }else if(resp == 'n' || resp == 'N'){
            Usuario user = new Usuario(nome, id);
            System.out.println("Dados do usuário:");
            System.out.println(user);
            operacao(user, sc);
            }

        sc.close();
    }
    public static void operacao(Usuario user, Scanner sc){
        System.out.print("\nDigite um valor para depositar: ");
        user.depositar(sc.nextDouble());

        System.out.println("\nDados atualizados:");
        System.out.println(user);

        System.out.print("\nDigite um valor para sacar: ");
        user.sacar(sc.nextDouble());

        System.out.println("\nDados atualizados:");
        System.out.println(user);
    }
}
