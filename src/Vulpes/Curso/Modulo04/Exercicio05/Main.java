package Vulpes.Curso.Modulo04.Exercicio05;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //Exercício com funcionários
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        //Usando Scanner
        System.out.print("Informe o número do funcionário: ");
        int func = sc.nextInt();
        System.out.print("Informe o número de horas trabalhadas: ");
        int horas = sc.nextInt();
        System.out.print("Informe o salário por hora: ");
        double s = sc.nextDouble();
        double salari = horas * s;

        System.out.printf("%nNUMBER = %d%nSALARY = U$ %.2f",func,salari);

        int a = 1;
        int b = 200;
        double c = 20.50;
        salari = b * c;

        System.out.println();
        System.out.printf("%nNUMBER = %d%nSALARY = U$ %.2f",a,salari);

        int d = 6;
        int e = 145;
        double f = 15.55;
        salari = e * f;

        System.out.println();
        System.out.printf("%nNUMBER = %d%nSALARY = U$ %.2f",d,salari);

        sc.close();
    }
}
