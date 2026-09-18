package Vulpes.Curso.Modulo05.Exercicio05.Lanchonete;

import java.util.Locale;
import java.util.Scanner;
import Vulpes.Curso.Modulo05.Exercicio05.Menu.Comidas;

public class Main {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.println("-programa de lanchonete-".toUpperCase());
        System.out.println("\n\t-menu-".toUpperCase() + "\nCÓDIGO\tESPECIFICAÇÃO\t   PREÇO\n" 
        + "1\tCachorro Quente\t   R$ 4.00"
        + "\n2\tX-salada\t   R$ 4.50"
        + "\n3\tX-Bacon\t\t   R$ 4.50"
        + "\n4\tTorrada Simples\t   R$ 2.00"
        + "\n5\tRefrigerante\t   R$ 1.50\n");

        System.out.print("Informe o código do produto: ");
        int codigo = sc.nextInt();
        System.out.print("Informe a quantidade do produto: ");
        int quantidade = sc.nextInt();

        if(codigo == 1){
            System.out.printf("Total: R$ %.2f",Comidas.CachorroQuente(quantidade));
        }else if(codigo == 2){
            System.out.printf("Total: R$ %.2f",Comidas.Xsalada(quantidade));
        }else if(codigo == 3){
            System.out.printf("Total: R$ %.2f",Comidas.Xbacon(quantidade));
        }else if(codigo == 4){
            System.out.printf("Total: R$ %.2f",Comidas.torrada(quantidade));
        }else if(codigo == 5){
            System.out.printf("Total: R$ %.2f",Comidas.refri(quantidade));
        }else{
            System.out.println("Inválido.");
        }

        sc.close();
        }
}
