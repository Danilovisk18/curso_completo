package Vulpes.Curso.Modulo08._01_criandoobjeto.Main;
import java.util.Locale;
import java.util.Scanner;

import Vulpes.Curso.Modulo08._01_criandoobjeto.Entities.Produto;

public class pro {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        
        Produto produto = new Produto();

        System.out.print("Informe o nome do produto: ");
        produto.nome = sc.nextLine();
        System.out.print("Informe o preço do produto: ");
        produto.pre = sc.nextDouble();
        System.out.print("Informe a quantidade: ");
        produto.qtd = sc.nextInt();

        System.out.print(produto);

        sc.close();
    }
}
