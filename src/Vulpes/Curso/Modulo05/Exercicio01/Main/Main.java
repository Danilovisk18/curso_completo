package Vulpes.Curso.Modulo05.Exercicio01.Main;
import java.util.Scanner;

import Vulpes.Curso.Modulo05.Exercicio01.Entities.SinalNumero; //Importando classe auxiliar

public class Main {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    //definindo a variavel sinal

    System.out.println("-programa para verificar sinal-".toUpperCase());
    System.out.print("Informe um valor qualquer: ");
    int valor = sc.nextInt();

    //O método sinal verifica se é positivo ou negativo retornando um valor lógico

    if(SinalNumero.sinal(valor)){
        System.out.println("O valor " + valor + " é negativo."); //quando verdadeiro é negativo
    }
    else{
        System.out.println("O valor " + valor + " é positivo.");
    }

    sc.close();
    }
}
