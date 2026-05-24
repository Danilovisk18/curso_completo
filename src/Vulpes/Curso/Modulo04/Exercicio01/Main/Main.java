package Vulpes.Curso.Modulo04.Exercicio01.Main;

import java.util.Locale;

public class Main {
    public static void main(String[] args){
        String product1 = "Computer", product2 = "Office Desk";

        int age = 30, code = 5290;
        char gender = 'F';

        double price1 = 2100.0, price2 = 650.50, measure = 53.234567;

        System.out.println("Products");
        System.out.printf("%s, which price is $ %.2f%n", product1, price1);
        System.out.printf("%s, which price is $ %.2f%n%n",product2, price2);
        System.out.println("Record " + age + " years old, code " + code + " and gender: " + gender + "\n");
        System.out.printf("Measue with eight decimal places: %.8f%n", measure);
        System.out.printf("Rounded (three decimal places): %.3f%n", measure);
        Locale.setDefault(Locale.US);
        System.out.printf("US decimal point: %.3f", measure);
    }
}
