package Vulpes.Curso.Modulo09._02_encapsulamento.Main;

import java.util.Locale;
import java.util.Scanner;

import Vulpes.Curso.Modulo09._02_encapsulamento.Entities.Product;

public class Principal {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enterproductdata: ");
        System.out.print("Name: ");
        String name= sc.nextLine();

        System.out.print("Price: ");
        double price= sc.nextDouble();

        Product product= new Product(name, price);

        product.setName("Computador");
        System.out.println("Atualizado: " + product.getName());

        product.setPrice(6000.00);
        System.out.println("Atualizado: " + product.getPrice());


        System.out.println();

        System.out.println(product);

        sc.close();
    }
}
