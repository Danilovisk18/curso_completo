package Vulpes.Curso.Modulo09._01_construtores.Main;

import java.util.Locale;
import java.util.Scanner;

import Vulpes.Curso.Modulo09._01_construtores.Entities.Product;

public class Principal {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc= new Scanner(System.in);


        System.out.println("Enterproductdata: ");
        System.out.print("Name: ");
        String name= sc.nextLine();

        System.out.print("Price: ");
        double price= sc.nextDouble();

        System.out.print("Quantityin stock: ");
        int quantity= sc.nextInt();

        Product product= new Product(name, price, quantity);

        System.out.println();
        System.out.println("Productdata: "+ product);
        System.out.println();
        System.out.print("Enter the number of products to be added in stock: ");
        quantity= sc.nextInt();

        product.addProducts(quantity);
        System.out.println();
        System.out.println("Updateddata: "+ product);
        System.out.println();
        System.out.print("Enter the number of products to be removed from stock: ");
        quantity= sc.nextInt();

        product.removeProducts(quantity);
        System.out.println();
        System.out.println("Updateddata: "+ product);
        sc.close();
}
}
