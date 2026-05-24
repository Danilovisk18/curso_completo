package Vulpes.Curso.Modulo04._02_funcoes_matematicas;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        //Função para tirar a raiz quadrada de um valor
        double A, x = 9.0 , B, y = 12.0;

        A = Math.sqrt(x); //A variável A recebe o valor da raiz quadrada de X
        B = Math.sqrt(y); //A variável B recebe o valor da raiz quadrada de Y

        System.out.println("Variável A com valor da raiz quadrada de x: " + A);
        System.out.println("Variável B com valor da raiz quadrada de y: " + B);

        //Função para elevar um valor pelo outro
        int C, Z = 2;
        double D;

        C = (int) Math.pow(x,Z);
        D = Math.pow(x, Z);

        System.out.println("Variável C com o valor de x elevado a z (9 elevado a 2): " + C);
        System.out.println("Variável D com o valor de x elevado a z (9 elevado a 2): " + D);

        //Função para obter um valor absoluto
        double E = -20.23425;
        double F;

        F = Math.abs(E);
        System.out.println("Variável F com valor absoluto de E: " + F);

        //Exemplo de uso
        System.out.println();
        System.out.println("-Fórmula de bhaskara-");
        System.out.print("Insira o valor de a\n>");
        double a = sc.nextDouble();
        System.out.print("\nInsira o valor de b\n>");
        double b = sc.nextDouble();
        System.out.print("\nInsira o valor de c\n>");
        double c = sc.nextDouble();
        System.out.println();

        double Delta = Math.pow(b,2.0) -4 * a * c;

        double x1 = (-b + Math.sqrt(Delta)) / (2.0 * a);
        double x2 = (-b - Math.sqrt(Delta)) / (2.0 * a);

        System.out.println("X1 = " + x1);
        System.out.println("X2 = " + x2);

        sc.close();
    }
}
